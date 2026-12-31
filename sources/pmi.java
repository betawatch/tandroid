// default package

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class pmi {
    public static final Object g = new Object();
    public static pmi h;
    public static HandlerThread i;
    public final HashMap a = new HashMap();
    public final Context b;
    public volatile od9 c;
    public final jt2 d;
    public final short e;
    public final int f;

    public pmi(Context context, Looper looper) {
        nii niiVar = new nii(this, (byte) 1);
        this.b = context.getApplicationContext();
        od9 od9Var = new od9(looper, niiVar);
        Looper.getMainLooper();
        this.c = od9Var;
        this.d = jt2.m();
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

    public final gt2 b(fgi fgiVar, z6h z6hVar, String str) {
        gt2 gt2Var;
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            pii piiVar = (pii) hashMap.get(fgiVar);
            if (piiVar == null) {
                piiVar = new pii(this, fgiVar);
                piiVar.a.put(z6hVar, z6hVar);
                gt2Var = piiVar.a(str);
                hashMap.put(fgiVar, piiVar);
            } else {
                this.c.removeMessages(0, fgiVar);
                if (piiVar.a.containsKey(z6hVar)) {
                    String fgiVar2 = fgiVar.toString();
                    StringBuilder sb = new StringBuilder(fgiVar2.length() + 81);
                    sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                    sb.append(fgiVar2);
                    throw new IllegalStateException(sb.toString());
                }
                piiVar.a.put(z6hVar, z6hVar);
                byte b = piiVar.b;
                if (b == 1) {
                    z6hVar.onServiceConnected(piiVar.f, piiVar.d);
                } else if (b == 2) {
                    gt2Var = piiVar.a(str);
                }
                gt2Var = null;
            }
            if (piiVar.c) {
                return gt2.f;
            }
            if (gt2Var == null) {
                gt2Var = new gt2(-1, null, null);
            }
            return gt2Var;
        }
    }

    public final void c(String str, String str2, ServiceConnection serviceConnection, boolean z) {
        fgi fgiVar = new fgi(str, str2, z);
        z6i.i(serviceConnection, "ServiceConnection must not be null");
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            pii piiVar = (pii) hashMap.get(fgiVar);
            if (piiVar == null) {
                String fgiVar2 = fgiVar.toString();
                StringBuilder sb = new StringBuilder(fgiVar2.length() + 50);
                sb.append("Nonexistent connection status for service config: ");
                sb.append(fgiVar2);
                throw new IllegalStateException(sb.toString());
            }
            if (!piiVar.a.containsKey(serviceConnection)) {
                String fgiVar3 = fgiVar.toString();
                StringBuilder sb2 = new StringBuilder(fgiVar3.length() + 76);
                sb2.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                sb2.append(fgiVar3);
                throw new IllegalStateException(sb2.toString());
            }
            piiVar.a.remove(serviceConnection);
            if (piiVar.a.isEmpty()) {
                this.c.sendMessageDelayed(this.c.obtainMessage(0, fgiVar), this.e);
            }
        }
    }
}
