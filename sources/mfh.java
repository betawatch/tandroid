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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class mfh implements ServiceConnection {
    public final HashMap a = new HashMap();
    public byte b = 2;
    public boolean c;
    public IBinder d;
    public final cdh e;
    public ComponentName f;
    public final /* synthetic */ njh h;

    public mfh(njh njhVar, cdh cdhVar) {
        this.h = njhVar;
        this.e = cdhVar;
    }

    public final mx2 a(String str) {
        try {
            Intent a = mhf.a(this.h.b, this.e);
            this.b = (byte) 3;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            if (Build.VERSION.SDK_INT >= 31) {
                StrictMode.setVmPolicy(qrf.a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
            }
            try {
                njh njhVar = this.h;
                jb5 jb5Var = njhVar.d;
                Context context = njhVar.b;
                cdh cdhVar = this.e;
                boolean X0 = jb5Var.X0(context, str, a, this, 4225);
                this.c = X0;
                if (X0) {
                    njhVar.c.sendMessageDelayed(njhVar.c.obtainMessage(1, cdhVar), njhVar.f);
                    return mx2.f;
                }
                this.b = (byte) 2;
                try {
                    njhVar.d.W0(njhVar.b, this);
                } catch (IllegalArgumentException unused) {
                }
                return new mx2(16, null, null);
            } finally {
                StrictMode.setVmPolicy(vmPolicy);
            }
        } catch (bhf e) {
            return e.a;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        njh njhVar = this.h;
        synchronized (njhVar.a) {
            njhVar.c.removeMessages(1, this.e);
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
        njh njhVar = this.h;
        synchronized (njhVar.a) {
            njhVar.c.removeMessages(1, this.e);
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
