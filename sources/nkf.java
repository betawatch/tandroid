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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class nkf implements ServiceConnection {
    public final HashMap a = new HashMap();
    public byte b = 2;
    public boolean c;
    public IBinder d;
    public final dif e;
    public ComponentName f;
    public final /* synthetic */ pof h;

    public nkf(pof pofVar, dif difVar) {
        this.h = pofVar;
        this.e = difVar;
    }

    public final mv2 a(String str) {
        try {
            Intent a = jmd.a(this.h.b, this.e);
            this.b = (byte) 3;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            if (Build.VERSION.SDK_INT >= 31) {
                StrictMode.setVmPolicy(owd.a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
            }
            try {
                pof pofVar = this.h;
                pv2 pv2Var = pofVar.d;
                Context context = pofVar.b;
                dif difVar = this.e;
                boolean Y = pv2Var.Y(context, str, a, this, 4225);
                this.c = Y;
                if (Y) {
                    pofVar.c.sendMessageDelayed(pofVar.c.obtainMessage(1, difVar), pofVar.f);
                    return mv2.f;
                }
                this.b = (byte) 2;
                try {
                    pofVar.d.X(pofVar.b, this);
                } catch (IllegalArgumentException unused) {
                }
                return new mv2(16, null, null);
            } finally {
                StrictMode.setVmPolicy(vmPolicy);
            }
        } catch (yld e) {
            return e.a;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        pof pofVar = this.h;
        synchronized (pofVar.a) {
            pofVar.c.removeMessages(1, this.e);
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
        pof pofVar = this.h;
        synchronized (pofVar.a) {
            pofVar.c.removeMessages(1, this.e);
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
