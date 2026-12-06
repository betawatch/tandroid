// default package

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class mmf {
    public static final Object g = new Object();
    public static mmf h;
    public static HandlerThread i;
    public final HashMap a = new HashMap();
    public final Context b;
    public volatile ag9 c;
    public final zu2 d;
    public final short e;
    public final int f;

    public mmf(Context context, Looper looper) {
        iif iifVar = new iif(this, (byte) 1);
        this.b = context.getApplicationContext();
        ag9 ag9Var = new ag9(looper, iifVar);
        Looper.getMainLooper();
        this.c = ag9Var;
        this.d = zu2.a();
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

    public final wu2 b(agf agfVar, q6e q6eVar, String str) {
        wu2 wu2Var;
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            kif kifVar = (kif) hashMap.get(agfVar);
            if (kifVar == null) {
                kifVar = new kif(this, agfVar);
                kifVar.a.put(q6eVar, q6eVar);
                wu2Var = kifVar.a(str);
                hashMap.put(agfVar, kifVar);
            } else {
                this.c.removeMessages(0, agfVar);
                if (kifVar.a.containsKey(q6eVar)) {
                    String agfVar2 = agfVar.toString();
                    StringBuilder sb = new StringBuilder(agfVar2.length() + 81);
                    sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                    sb.append(agfVar2);
                    throw new IllegalStateException(sb.toString());
                }
                kifVar.a.put(q6eVar, q6eVar);
                byte b = kifVar.b;
                if (b == 1) {
                    q6eVar.onServiceConnected(kifVar.f, kifVar.d);
                } else if (b == 2) {
                    wu2Var = kifVar.a(str);
                }
                wu2Var = null;
            }
            if (kifVar.c) {
                return wu2.f;
            }
            if (wu2Var == null) {
                wu2Var = new wu2(-1, null, null);
            }
            return wu2Var;
        }
    }

    public final void c(String str, String str2, ServiceConnection serviceConnection, boolean z) {
        agf agfVar = new agf(str, str2, z);
        r4f.i(serviceConnection, "ServiceConnection must not be null");
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            kif kifVar = (kif) hashMap.get(agfVar);
            if (kifVar == null) {
                String agfVar2 = agfVar.toString();
                StringBuilder sb = new StringBuilder(agfVar2.length() + 50);
                sb.append("Nonexistent connection status for service config: ");
                sb.append(agfVar2);
                throw new IllegalStateException(sb.toString());
            }
            if (!kifVar.a.containsKey(serviceConnection)) {
                String agfVar3 = agfVar.toString();
                StringBuilder sb2 = new StringBuilder(agfVar3.length() + 76);
                sb2.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                sb2.append(agfVar3);
                throw new IllegalStateException(sb2.toString());
            }
            kifVar.a.remove(serviceConnection);
            if (kifVar.a.isEmpty()) {
                this.c.sendMessageDelayed(this.c.obtainMessage(0, agfVar), this.e);
            }
        }
    }
}
