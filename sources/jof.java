// default package

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class jof implements ServiceConnection {
    public final HashMap a = new HashMap();
    public byte b = 2;
    public boolean c;
    public IBinder d;
    public final zlf e;
    public ComponentName f;
    public final /* synthetic */ lsf h;

    public jof(lsf lsfVar, zlf zlfVar) {
        this.h = lsfVar;
        this.e = zlfVar;
    }

    public final kv2 a(String str) {
        try {
            Intent a = eqd.a(this.h.b, this.e);
            this.b = (byte) 3;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            if (Build.VERSION.SDK_INT >= 31) {
                StrictMode.setVmPolicy(n0e.a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
            }
            try {
                lsf lsfVar = this.h;
                d65 d65Var = lsfVar.d;
                Context context = lsfVar.b;
                zlf zlfVar = this.e;
                boolean H = d65Var.H(context, str, a, this, 4225);
                this.c = H;
                if (H) {
                    lsfVar.c.sendMessageDelayed(lsfVar.c.obtainMessage(1, zlfVar), lsfVar.f);
                    return kv2.f;
                }
                this.b = (byte) 2;
                try {
                    lsfVar.d.F(lsfVar.b, this);
                } catch (IllegalArgumentException unused) {
                }
                return new kv2(16, null, null);
            } finally {
                StrictMode.setVmPolicy(vmPolicy);
            }
        } catch (tpd e) {
            return e.a;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        lsf lsfVar = this.h;
        synchronized (lsfVar.a) {
            lsfVar.c.removeMessages(1, this.e);
            this.d = iBinder;
            this.f = componentName;
            Iterator it = this.a.values().iterator();
            while (it.hasNext()) {
                ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
            }
            this.b = (byte) 1;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        lsf lsfVar = this.h;
        synchronized (lsfVar.a) {
            lsfVar.c.removeMessages(1, this.e);
            this.d = null;
            this.f = componentName;
            Iterator it = this.a.values().iterator();
            while (it.hasNext()) {
                ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
            }
            this.b = (byte) 2;
        }
    }
}
