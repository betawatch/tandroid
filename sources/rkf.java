// default package

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class rkf {
    public static final Object g = new Object();
    public static rkf h;
    public static HandlerThread i;
    public final HashMap a = new HashMap();
    public final Context b;
    public volatile le9 c;
    public final vu2 d;
    public final short e;
    public final int f;

    public rkf(Context context, Looper looper) {
        ngf ngfVar = new ngf(this, (byte) 1);
        this.b = context.getApplicationContext();
        le9 le9Var = new le9(looper, ngfVar);
        Looper.getMainLooper();
        this.c = le9Var;
        this.d = vu2.H();
        this.e = (short) 5000;
        this.f = 300000;
    }

    public static HandlerThread a() {
        synchronized (g) {
            HandlerThread handlerThread = i;
            if (handlerThread != null) {
                return handlerThread;
            }
            HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
            i = handlerThread2;
            handlerThread2.start();
            return i;
        }
    }

    public final su2 b(fef fefVar, v4e v4eVar, String str) {
        su2 su2Var;
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            pgf pgfVar = (pgf) hashMap.get(fefVar);
            if (pgfVar == null) {
                pgfVar = new pgf(this, fefVar);
                pgfVar.a.put(v4eVar, v4eVar);
                su2Var = pgfVar.a(str);
                hashMap.put(fefVar, pgfVar);
            } else {
                this.c.removeMessages(0, fefVar);
                if (pgfVar.a.containsKey(v4eVar)) {
                    String fefVar2 = fefVar.toString();
                    StringBuilder sb = new StringBuilder(fefVar2.length() + 81);
                    sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                    sb.append(fefVar2);
                    throw new IllegalStateException(sb.toString());
                }
                pgfVar.a.put(v4eVar, v4eVar);
                byte b = pgfVar.b;
                if (b == 1) {
                    v4eVar.onServiceConnected(pgfVar.f, pgfVar.d);
                } else if (b == 2) {
                    su2Var = pgfVar.a(str);
                }
                su2Var = null;
            }
            if (pgfVar.c) {
                return su2.f;
            }
            if (su2Var == null) {
                su2Var = new su2(-1, null, null);
            }
            return su2Var;
        }
    }

    public final void c(String str, String str2, ServiceConnection serviceConnection, boolean z) {
        fef fefVar = new fef(str, str2, z);
        u2f.i(serviceConnection, "ServiceConnection must not be null");
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            pgf pgfVar = (pgf) hashMap.get(fefVar);
            if (pgfVar == null) {
                String fefVar2 = fefVar.toString();
                StringBuilder sb = new StringBuilder(fefVar2.length() + 50);
                sb.append("Nonexistent connection status for service config: ");
                sb.append(fefVar2);
                throw new IllegalStateException(sb.toString());
            }
            if (!pgfVar.a.containsKey(serviceConnection)) {
                String fefVar3 = fefVar.toString();
                StringBuilder sb2 = new StringBuilder(fefVar3.length() + 76);
                sb2.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                sb2.append(fefVar3);
                throw new IllegalStateException(sb2.toString());
            }
            pgfVar.a.remove(serviceConnection);
            if (pgfVar.a.isEmpty()) {
                this.c.sendMessageDelayed(this.c.obtainMessage(0, fefVar), this.e);
            }
        }
    }
}
