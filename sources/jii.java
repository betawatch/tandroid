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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class jii implements ServiceConnection {
    public final HashMap a = new HashMap();
    public byte b = 2;
    public boolean c;
    public IBinder d;
    public final yfi e;
    public ComponentName f;
    public final /* synthetic */ jmi h;

    public jii(jmi jmiVar, yfi yfiVar) {
        this.h = jmiVar;
        this.e = yfiVar;
    }

    public final ks2 a(String str) {
        try {
            Intent a = lkg.a(this.h.b, this.e);
            this.b = (byte) 3;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            if (Build.VERSION.SDK_INT >= 31) {
                StrictMode.setVmPolicy(pug.a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
            }
            try {
                jmi jmiVar = this.h;
                t25 t25Var = jmiVar.d;
                Context context = jmiVar.b;
                yfi yfiVar = this.e;
                boolean O = t25Var.O(context, str, a, this, 4225);
                this.c = O;
                if (O) {
                    jmiVar.c.sendMessageDelayed(jmiVar.c.obtainMessage(1, yfiVar), jmiVar.f);
                    return ks2.f;
                }
                this.b = (byte) 2;
                try {
                    jmiVar.d.L(jmiVar.b, this);
                } catch (IllegalArgumentException unused) {
                }
                return new ks2(16, null, null);
            } finally {
                StrictMode.setVmPolicy(vmPolicy);
            }
        } catch (akg e) {
            return e.a;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        jmi jmiVar = this.h;
        synchronized (jmiVar.a) {
            jmiVar.c.removeMessages(1, this.e);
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
        jmi jmiVar = this.h;
        synchronized (jmiVar.a) {
            jmiVar.c.removeMessages(1, this.e);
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
