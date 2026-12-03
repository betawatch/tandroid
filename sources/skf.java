// default package

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class skf {
    public static final Object g = new Object();
    public static skf h;
    public static HandlerThread i;
    public final HashMap a = new HashMap();
    public final Context b;
    public volatile le9 c;
    public final uu2 d;
    public final short e;
    public final int f;

    public skf(Context context, Looper looper) {
        ogf ogfVar = new ogf(this, (byte) 1);
        this.b = context.getApplicationContext();
        le9 le9Var = new le9(looper, ogfVar);
        Looper.getMainLooper();
        this.c = le9Var;
        this.d = uu2.H();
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

    public final ru2 b(gef gefVar, w4e w4eVar, String str) {
        ru2 ru2Var;
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            qgf qgfVar = (qgf) hashMap.get(gefVar);
            if (qgfVar == null) {
                qgfVar = new qgf(this, gefVar);
                qgfVar.a.put(w4eVar, w4eVar);
                ru2Var = qgfVar.a(str);
                hashMap.put(gefVar, qgfVar);
            } else {
                this.c.removeMessages(0, gefVar);
                if (qgfVar.a.containsKey(w4eVar)) {
                    String gefVar2 = gefVar.toString();
                    StringBuilder sb = new StringBuilder(gefVar2.length() + 81);
                    sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                    sb.append(gefVar2);
                    throw new IllegalStateException(sb.toString());
                }
                qgfVar.a.put(w4eVar, w4eVar);
                byte b = qgfVar.b;
                if (b == 1) {
                    w4eVar.onServiceConnected(qgfVar.f, qgfVar.d);
                } else if (b == 2) {
                    ru2Var = qgfVar.a(str);
                }
                ru2Var = null;
            }
            if (qgfVar.c) {
                return ru2.f;
            }
            if (ru2Var == null) {
                ru2Var = new ru2(-1, null, null);
            }
            return ru2Var;
        }
    }

    public final void c(String str, String str2, ServiceConnection serviceConnection, boolean z) {
        gef gefVar = new gef(str, str2, z);
        v2f.i(serviceConnection, "ServiceConnection must not be null");
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            qgf qgfVar = (qgf) hashMap.get(gefVar);
            if (qgfVar == null) {
                String gefVar2 = gefVar.toString();
                StringBuilder sb = new StringBuilder(gefVar2.length() + 50);
                sb.append("Nonexistent connection status for service config: ");
                sb.append(gefVar2);
                throw new IllegalStateException(sb.toString());
            }
            if (!qgfVar.a.containsKey(serviceConnection)) {
                String gefVar3 = gefVar.toString();
                StringBuilder sb2 = new StringBuilder(gefVar3.length() + 76);
                sb2.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                sb2.append(gefVar3);
                throw new IllegalStateException(sb2.toString());
            }
            qgfVar.a.remove(serviceConnection);
            if (qgfVar.a.isEmpty()) {
                this.c.sendMessageDelayed(this.c.obtainMessage(0, gefVar), this.e);
            }
        }
    }
}
