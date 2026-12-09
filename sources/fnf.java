// default package

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class fnf {
    public static final Object g = new Object();
    public static fnf h;
    public static HandlerThread i;
    public final HashMap a = new HashMap();
    public final Context b;
    public volatile eh9 c;
    public final ev2 d;
    public final short e;
    public final int f;

    public fnf(Context context, Looper looper) {
        bjf bjfVar = new bjf(this, (byte) 1);
        this.b = context.getApplicationContext();
        eh9 eh9Var = new eh9(looper, bjfVar);
        Looper.getMainLooper();
        this.c = eh9Var;
        this.d = ev2.a();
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

    public final bv2 b(tgf tgfVar, j7e j7eVar, String str) {
        bv2 bv2Var;
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            djf djfVar = (djf) hashMap.get(tgfVar);
            if (djfVar == null) {
                djfVar = new djf(this, tgfVar);
                djfVar.a.put(j7eVar, j7eVar);
                bv2Var = djfVar.a(str);
                hashMap.put(tgfVar, djfVar);
            } else {
                this.c.removeMessages(0, tgfVar);
                if (djfVar.a.containsKey(j7eVar)) {
                    String tgfVar2 = tgfVar.toString();
                    StringBuilder sb = new StringBuilder(tgfVar2.length() + 81);
                    sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                    sb.append(tgfVar2);
                    throw new IllegalStateException(sb.toString());
                }
                djfVar.a.put(j7eVar, j7eVar);
                byte b = djfVar.b;
                if (b == 1) {
                    j7eVar.onServiceConnected(djfVar.f, djfVar.d);
                } else if (b == 2) {
                    bv2Var = djfVar.a(str);
                }
                bv2Var = null;
            }
            if (djfVar.c) {
                return bv2.f;
            }
            if (bv2Var == null) {
                bv2Var = new bv2(-1, null, null);
            }
            return bv2Var;
        }
    }

    public final void c(String str, String str2, ServiceConnection serviceConnection, boolean z) {
        tgf tgfVar = new tgf(str, str2, z);
        o5f.i(serviceConnection, "ServiceConnection must not be null");
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            djf djfVar = (djf) hashMap.get(tgfVar);
            if (djfVar == null) {
                String tgfVar2 = tgfVar.toString();
                StringBuilder sb = new StringBuilder(tgfVar2.length() + 50);
                sb.append("Nonexistent connection status for service config: ");
                sb.append(tgfVar2);
                throw new IllegalStateException(sb.toString());
            }
            if (!djfVar.a.containsKey(serviceConnection)) {
                String tgfVar3 = tgfVar.toString();
                StringBuilder sb2 = new StringBuilder(tgfVar3.length() + 76);
                sb2.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                sb2.append(tgfVar3);
                throw new IllegalStateException(sb2.toString());
            }
            djfVar.a.remove(serviceConnection);
            if (djfVar.a.isEmpty()) {
                this.c.sendMessageDelayed(this.c.obtainMessage(0, tgfVar), this.e);
            }
        }
    }
}
