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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class nef implements ServiceConnection {
    public final HashMap a = new HashMap();
    public byte b = 2;
    public boolean c;
    public IBinder d;
    public final dcf e;
    public ComponentName f;
    public final /* synthetic */ pif h;

    public nef(pif pifVar, dcf dcfVar) {
        this.h = pifVar;
        this.e = dcfVar;
    }

    public final gt2 a(String str) {
        try {
            Intent a = hgd.a(this.h.b, this.e);
            this.b = (byte) 3;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            if (Build.VERSION.SDK_INT >= 31) {
                StrictMode.setVmPolicy(nqd.a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
            }
            try {
                pif pifVar = this.h;
                o15 o15Var = pifVar.d;
                Context context = pifVar.b;
                dcf dcfVar = this.e;
                boolean L = o15Var.L(context, str, a, this, 4225);
                this.c = L;
                if (L) {
                    pifVar.c.sendMessageDelayed(pifVar.c.obtainMessage(1, dcfVar), pifVar.f);
                    return gt2.f;
                }
                this.b = (byte) 2;
                try {
                    pifVar.d.K(pifVar.b, this);
                } catch (IllegalArgumentException unused) {
                }
                return new gt2(16, null, null);
            } finally {
                StrictMode.setVmPolicy(vmPolicy);
            }
        } catch (wfd e) {
            return e.a;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        pif pifVar = this.h;
        synchronized (pifVar.a) {
            pifVar.c.removeMessages(1, this.e);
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
        pif pifVar = this.h;
        synchronized (pifVar.a) {
            pifVar.c.removeMessages(1, this.e);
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
