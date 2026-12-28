// default package

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class kbi {
    public static final Object g = new Object();
    public static kbi h;
    public static HandlerThread i;
    public final HashMap a = new HashMap();
    public final Context b;
    public volatile gh9 c;
    public final i75 d;
    public final short e;
    public final int f;

    public kbi(Context context, Looper looper) {
        h7i h7iVar = new h7i(this, (byte) 1);
        this.b = context.getApplicationContext();
        gh9 gh9Var = new gh9(looper, h7iVar);
        Looper.getMainLooper();
        this.c = gh9Var;
        this.d = i75.A();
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

    public final vu2 b(z4i z4iVar, rvg rvgVar, String str) {
        vu2 vu2Var;
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            j7i j7iVar = (j7i) hashMap.get(z4iVar);
            if (j7iVar == null) {
                j7iVar = new j7i(this, z4iVar);
                j7iVar.a.put(rvgVar, rvgVar);
                vu2Var = j7iVar.a(str);
                hashMap.put(z4iVar, j7iVar);
            } else {
                this.c.removeMessages(0, z4iVar);
                if (j7iVar.a.containsKey(rvgVar)) {
                    String z4iVar2 = z4iVar.toString();
                    StringBuilder sb = new StringBuilder(z4iVar2.length() + 81);
                    sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                    sb.append(z4iVar2);
                    throw new IllegalStateException(sb.toString());
                }
                j7iVar.a.put(rvgVar, rvgVar);
                byte b = j7iVar.b;
                if (b == 1) {
                    rvgVar.onServiceConnected(j7iVar.f, j7iVar.d);
                } else if (b == 2) {
                    vu2Var = j7iVar.a(str);
                }
                vu2Var = null;
            }
            if (j7iVar.c) {
                return vu2.f;
            }
            if (vu2Var == null) {
                vu2Var = new vu2(-1, null, null);
            }
            return vu2Var;
        }
    }

    public final void c(String str, String str2, ServiceConnection serviceConnection, boolean z) {
        z4i z4iVar = new z4i(str, str2, z);
        dvh.i(serviceConnection, "ServiceConnection must not be null");
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            j7i j7iVar = (j7i) hashMap.get(z4iVar);
            if (j7iVar == null) {
                String z4iVar2 = z4iVar.toString();
                StringBuilder sb = new StringBuilder(z4iVar2.length() + 50);
                sb.append("Nonexistent connection status for service config: ");
                sb.append(z4iVar2);
                throw new IllegalStateException(sb.toString());
            }
            if (!j7iVar.a.containsKey(serviceConnection)) {
                String z4iVar3 = z4iVar.toString();
                StringBuilder sb2 = new StringBuilder(z4iVar3.length() + 76);
                sb2.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                sb2.append(z4iVar3);
                throw new IllegalStateException(sb2.toString());
            }
            j7iVar.a.remove(serviceConnection);
            if (j7iVar.a.isEmpty()) {
                this.c.sendMessageDelayed(this.c.obtainMessage(0, z4iVar), this.e);
            }
        }
    }
}
