// default package

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class jmi {
    public static final Object g = new Object();
    public static jmi h;
    public static HandlerThread i;
    public final HashMap a = new HashMap();
    public final Context b;
    public volatile v99 c;
    public final t25 d;
    public final short e;
    public final int f;

    public jmi(Context context, Looper looper) {
        hii hiiVar = new hii(this, (byte) 1);
        this.b = context.getApplicationContext();
        v99 v99Var = new v99(looper, hiiVar);
        Looper.getMainLooper();
        this.c = v99Var;
        this.d = t25.x();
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

    public final ks2 b(yfi yfiVar, s6h s6hVar, String str) {
        ks2 ks2Var;
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            jii jiiVar = (jii) hashMap.get(yfiVar);
            if (jiiVar == null) {
                jiiVar = new jii(this, yfiVar);
                jiiVar.a.put(s6hVar, s6hVar);
                ks2Var = jiiVar.a(str);
                hashMap.put(yfiVar, jiiVar);
            } else {
                this.c.removeMessages(0, yfiVar);
                if (jiiVar.a.containsKey(s6hVar)) {
                    String yfiVar2 = yfiVar.toString();
                    StringBuilder sb = new StringBuilder(yfiVar2.length() + 81);
                    sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                    sb.append(yfiVar2);
                    throw new IllegalStateException(sb.toString());
                }
                jiiVar.a.put(s6hVar, s6hVar);
                byte b = jiiVar.b;
                if (b == 1) {
                    s6hVar.onServiceConnected(jiiVar.f, jiiVar.d);
                } else if (b == 2) {
                    ks2Var = jiiVar.a(str);
                }
                ks2Var = null;
            }
            if (jiiVar.c) {
                return ks2.f;
            }
            if (ks2Var == null) {
                ks2Var = new ks2(-1, null, null);
            }
            return ks2Var;
        }
    }

    public final void c(String str, String str2, ServiceConnection serviceConnection, boolean z) {
        yfi yfiVar = new yfi(str, str2, z);
        c7i.i(serviceConnection, "ServiceConnection must not be null");
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            jii jiiVar = (jii) hashMap.get(yfiVar);
            if (jiiVar == null) {
                String yfiVar2 = yfiVar.toString();
                StringBuilder sb = new StringBuilder(yfiVar2.length() + 50);
                sb.append("Nonexistent connection status for service config: ");
                sb.append(yfiVar2);
                throw new IllegalStateException(sb.toString());
            }
            if (!jiiVar.a.containsKey(serviceConnection)) {
                String yfiVar3 = yfiVar.toString();
                StringBuilder sb2 = new StringBuilder(yfiVar3.length() + 76);
                sb2.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                sb2.append(yfiVar3);
                throw new IllegalStateException(sb2.toString());
            }
            jiiVar.a.remove(serviceConnection);
            if (jiiVar.a.isEmpty()) {
                this.c.sendMessageDelayed(this.c.obtainMessage(0, yfiVar), this.e);
            }
        }
    }
}
