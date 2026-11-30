// default package

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class pif {
    public static final Object g = new Object();
    public static pif h;
    public static HandlerThread i;
    public final HashMap a = new HashMap();
    public final Context b;
    public volatile qc9 c;
    public final o15 d;
    public final short e;
    public final int f;

    public pif(Context context, Looper looper) {
        lef lefVar = new lef(this, (byte) 1);
        this.b = context.getApplicationContext();
        qc9 qc9Var = new qc9(looper, lefVar);
        Looper.getMainLooper();
        this.c = qc9Var;
        this.d = o15.F();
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

    public final gt2 b(dcf dcfVar, t2e t2eVar, String str) {
        gt2 gt2Var;
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            nef nefVar = (nef) hashMap.get(dcfVar);
            if (nefVar == null) {
                nefVar = new nef(this, dcfVar);
                nefVar.a.put(t2eVar, t2eVar);
                gt2Var = nefVar.a(str);
                hashMap.put(dcfVar, nefVar);
            } else {
                this.c.removeMessages(0, dcfVar);
                if (nefVar.a.containsKey(t2eVar)) {
                    String dcfVar2 = dcfVar.toString();
                    StringBuilder sb = new StringBuilder(dcfVar2.length() + 81);
                    sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                    sb.append(dcfVar2);
                    throw new IllegalStateException(sb.toString());
                }
                nefVar.a.put(t2eVar, t2eVar);
                byte b = nefVar.b;
                if (b == 1) {
                    t2eVar.onServiceConnected(nefVar.f, nefVar.d);
                } else if (b == 2) {
                    gt2Var = nefVar.a(str);
                }
                gt2Var = null;
            }
            if (nefVar.c) {
                return gt2.f;
            }
            if (gt2Var == null) {
                gt2Var = new gt2(-1, null, null);
            }
            return gt2Var;
        }
    }

    public final void c(String str, String str2, ServiceConnection serviceConnection, boolean z) {
        dcf dcfVar = new dcf(str, str2, z);
        r0f.i(serviceConnection, "ServiceConnection must not be null");
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            nef nefVar = (nef) hashMap.get(dcfVar);
            if (nefVar == null) {
                String dcfVar2 = dcfVar.toString();
                StringBuilder sb = new StringBuilder(dcfVar2.length() + 50);
                sb.append("Nonexistent connection status for service config: ");
                sb.append(dcfVar2);
                throw new IllegalStateException(sb.toString());
            }
            if (!nefVar.a.containsKey(serviceConnection)) {
                String dcfVar3 = dcfVar.toString();
                StringBuilder sb2 = new StringBuilder(dcfVar3.length() + 76);
                sb2.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                sb2.append(dcfVar3);
                throw new IllegalStateException(sb2.toString());
            }
            nefVar.a.remove(serviceConnection);
            if (nefVar.a.isEmpty()) {
                this.c.sendMessageDelayed(this.c.obtainMessage(0, dcfVar), this.e);
            }
        }
    }
}
