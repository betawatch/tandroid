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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class kif implements ServiceConnection {
    public final HashMap a = new HashMap();
    public byte b = 2;
    public boolean c;
    public IBinder d;
    public final agf e;
    public ComponentName f;
    public final /* synthetic */ mmf h;

    public kif(mmf mmfVar, agf agfVar) {
        this.h = mmfVar;
        this.e = agfVar;
    }

    public final wu2 a(String str) {
        try {
            Intent a = ekd.a(this.h.b, this.e);
            this.b = (byte) 3;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            if (Build.VERSION.SDK_INT >= 31) {
                StrictMode.setVmPolicy(lud.a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
            }
            try {
                mmf mmfVar = this.h;
                zu2 zu2Var = mmfVar.d;
                Context context = mmfVar.b;
                agf agfVar = this.e;
                boolean c = zu2Var.c(context, str, a, this, 4225);
                this.c = c;
                if (c) {
                    mmfVar.c.sendMessageDelayed(mmfVar.c.obtainMessage(1, agfVar), mmfVar.f);
                    return wu2.f;
                }
                this.b = (byte) 2;
                try {
                    mmfVar.d.b(mmfVar.b, this);
                } catch (IllegalArgumentException unused) {
                }
                return new wu2(16, null, null);
            } finally {
                StrictMode.setVmPolicy(vmPolicy);
            }
        } catch (tjd e) {
            return e.a;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        mmf mmfVar = this.h;
        synchronized (mmfVar.a) {
            mmfVar.c.removeMessages(1, this.e);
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
        mmf mmfVar = this.h;
        synchronized (mmfVar.a) {
            mmfVar.c.removeMessages(1, this.e);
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
