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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class bhh implements ServiceConnection {
    public final HashMap a = new HashMap();
    public byte b = 2;
    public boolean c;
    public IBinder d;
    public final reh e;
    public ComponentName f;
    public final /* synthetic */ clh h;

    public bhh(clh clhVar, reh rehVar) {
        this.h = clhVar;
        this.e = rehVar;
    }

    public final nx2 a(String str) {
        try {
            Intent a = bjf.a(this.h.b, this.e);
            this.b = (byte) 3;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            if (Build.VERSION.SDK_INT >= 31) {
                StrictMode.setVmPolicy(ftf.a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
            }
            try {
                clh clhVar = this.h;
                kb5 kb5Var = clhVar.d;
                Context context = clhVar.b;
                reh rehVar = this.e;
                boolean X0 = kb5Var.X0(context, str, a, this, 4225);
                this.c = X0;
                if (X0) {
                    clhVar.c.sendMessageDelayed(clhVar.c.obtainMessage(1, rehVar), clhVar.f);
                    return nx2.f;
                }
                this.b = (byte) 2;
                try {
                    clhVar.d.W0(clhVar.b, this);
                } catch (IllegalArgumentException unused) {
                }
                return new nx2(16, null, null);
            } finally {
                StrictMode.setVmPolicy(vmPolicy);
            }
        } catch (qif e) {
            return e.a;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        clh clhVar = this.h;
        synchronized (clhVar.a) {
            clhVar.c.removeMessages(1, this.e);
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
        clh clhVar = this.h;
        synchronized (clhVar.a) {
            clhVar.c.removeMessages(1, this.e);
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
