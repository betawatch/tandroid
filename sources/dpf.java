// default package

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class dpf {
    public static final Object g = new Object();
    public static dpf h;
    public static HandlerThread i;
    public final HashMap a = new HashMap();
    public final Context b;
    public volatile di9 c;
    public final pv2 d;
    public final short e;
    public final int f;

    public dpf(Context context, Looper looper) {
        zkf zkfVar = new zkf(this, (byte) 1);
        this.b = context.getApplicationContext();
        di9 di9Var = new di9(looper, zkfVar);
        Looper.getMainLooper();
        this.c = di9Var;
        this.d = pv2.R();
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

    public final mv2 b(rif rifVar, i9e i9eVar, String str) {
        mv2 mv2Var;
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            blf blfVar = (blf) hashMap.get(rifVar);
            if (blfVar == null) {
                blfVar = new blf(this, rifVar);
                blfVar.a.put(i9eVar, i9eVar);
                mv2Var = blfVar.a(str);
                hashMap.put(rifVar, blfVar);
            } else {
                this.c.removeMessages(0, rifVar);
                if (blfVar.a.containsKey(i9eVar)) {
                    String rifVar2 = rifVar.toString();
                    StringBuilder sb = new StringBuilder(rifVar2.length() + 81);
                    sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                    sb.append(rifVar2);
                    throw new IllegalStateException(sb.toString());
                }
                blfVar.a.put(i9eVar, i9eVar);
                byte b = blfVar.b;
                if (b == 1) {
                    i9eVar.onServiceConnected(blfVar.f, blfVar.d);
                } else if (b == 2) {
                    mv2Var = blfVar.a(str);
                }
                mv2Var = null;
            }
            if (blfVar.c) {
                return mv2.f;
            }
            if (mv2Var == null) {
                mv2Var = new mv2(-1, null, null);
            }
            return mv2Var;
        }
    }

    public final void c(String str, String str2, ServiceConnection serviceConnection, boolean z) {
        rif rifVar = new rif(str, str2, z);
        n7f.i(serviceConnection, "ServiceConnection must not be null");
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            blf blfVar = (blf) hashMap.get(rifVar);
            if (blfVar == null) {
                String rifVar2 = rifVar.toString();
                StringBuilder sb = new StringBuilder(rifVar2.length() + 50);
                sb.append("Nonexistent connection status for service config: ");
                sb.append(rifVar2);
                throw new IllegalStateException(sb.toString());
            }
            if (!blfVar.a.containsKey(serviceConnection)) {
                String rifVar3 = rifVar.toString();
                StringBuilder sb2 = new StringBuilder(rifVar3.length() + 76);
                sb2.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                sb2.append(rifVar3);
                throw new IllegalStateException(sb2.toString());
            }
            blfVar.a.remove(serviceConnection);
            if (blfVar.a.isEmpty()) {
                this.c.sendMessageDelayed(this.c.obtainMessage(0, rifVar), this.e);
            }
        }
    }
}
