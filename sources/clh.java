// default package

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class clh {
    public static final Object g = new Object();
    public static clh h;
    public static HandlerThread i;
    public final HashMap a = new HashMap();
    public final Context b;
    public volatile lq9 c;
    public final kb5 d;
    public final short e;
    public final int f;

    public clh(Context context, Looper looper) {
        zgh zghVar = new zgh(this, (byte) 1);
        this.b = context.getApplicationContext();
        lq9 lq9Var = new lq9(looper, zghVar);
        Looper.getMainLooper();
        this.c = lq9Var;
        this.d = kb5.Q0();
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

    public final nx2 b(reh rehVar, k5g k5gVar, String str) {
        nx2 nx2Var;
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            bhh bhhVar = (bhh) hashMap.get(rehVar);
            if (bhhVar == null) {
                bhhVar = new bhh(this, rehVar);
                bhhVar.a.put(k5gVar, k5gVar);
                nx2Var = bhhVar.a(str);
                hashMap.put(rehVar, bhhVar);
            } else {
                this.c.removeMessages(0, rehVar);
                if (bhhVar.a.containsKey(k5gVar)) {
                    String rehVar2 = rehVar.toString();
                    StringBuilder sb = new StringBuilder(rehVar2.length() + 81);
                    sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                    sb.append(rehVar2);
                    throw new IllegalStateException(sb.toString());
                }
                bhhVar.a.put(k5gVar, k5gVar);
                byte b = bhhVar.b;
                if (b == 1) {
                    k5gVar.onServiceConnected(bhhVar.f, bhhVar.d);
                } else if (b == 2) {
                    nx2Var = bhhVar.a(str);
                }
                nx2Var = null;
            }
            if (bhhVar.c) {
                return nx2.f;
            }
            if (nx2Var == null) {
                nx2Var = new nx2(-1, null, null);
            }
            return nx2Var;
        }
    }

    public final void c(String str, String str2, ServiceConnection serviceConnection, boolean z) {
        reh rehVar = new reh(str, str2, z);
        g4h.i(serviceConnection, "ServiceConnection must not be null");
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            bhh bhhVar = (bhh) hashMap.get(rehVar);
            if (bhhVar == null) {
                String rehVar2 = rehVar.toString();
                StringBuilder sb = new StringBuilder(rehVar2.length() + 50);
                sb.append("Nonexistent connection status for service config: ");
                sb.append(rehVar2);
                throw new IllegalStateException(sb.toString());
            }
            if (!bhhVar.a.containsKey(serviceConnection)) {
                String rehVar3 = rehVar.toString();
                StringBuilder sb2 = new StringBuilder(rehVar3.length() + 76);
                sb2.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                sb2.append(rehVar3);
                throw new IllegalStateException(sb2.toString());
            }
            bhhVar.a.remove(serviceConnection);
            if (bhhVar.a.isEmpty()) {
                this.c.sendMessageDelayed(this.c.obtainMessage(0, rehVar), this.e);
            }
        }
    }
}
