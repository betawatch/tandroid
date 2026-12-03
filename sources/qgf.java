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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class qgf implements ServiceConnection {
    public final HashMap a = new HashMap();
    public byte b = 2;
    public boolean c;
    public IBinder d;
    public final gef e;
    public ComponentName f;
    public final /* synthetic */ skf h;

    public qgf(skf skfVar, gef gefVar) {
        this.h = skfVar;
        this.e = gefVar;
    }

    public final ru2 a(String str) {
        try {
            Intent a = kid.a(this.h.b, this.e);
            this.b = (byte) 3;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            if (Build.VERSION.SDK_INT >= 31) {
                StrictMode.setVmPolicy(rsd.a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
            }
            try {
                skf skfVar = this.h;
                uu2 uu2Var = skfVar.d;
                Context context = skfVar.b;
                gef gefVar = this.e;
                boolean N = uu2Var.N(context, str, a, this, 4225);
                this.c = N;
                if (N) {
                    skfVar.c.sendMessageDelayed(skfVar.c.obtainMessage(1, gefVar), skfVar.f);
                    return ru2.f;
                }
                this.b = (byte) 2;
                try {
                    skfVar.d.L(skfVar.b, this);
                } catch (IllegalArgumentException unused) {
                }
                return new ru2(16, null, null);
            } finally {
                StrictMode.setVmPolicy(vmPolicy);
            }
        } catch (zhd e) {
            return e.a;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        skf skfVar = this.h;
        synchronized (skfVar.a) {
            skfVar.c.removeMessages(1, this.e);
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
        skf skfVar = this.h;
        synchronized (skfVar.a) {
            skfVar.c.removeMessages(1, this.e);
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
