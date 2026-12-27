// default package

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class njh {
    public static final Object g = new Object();
    public static njh h;
    public static HandlerThread i;
    public final HashMap a = new HashMap();
    public final Context b;
    public volatile mp9 c;
    public final jb5 d;
    public final short e;
    public final int f;

    public njh(Context context, Looper looper) {
        kfh kfhVar = new kfh(this, (byte) 1);
        this.b = context.getApplicationContext();
        mp9 mp9Var = new mp9(looper, kfhVar);
        Looper.getMainLooper();
        this.c = mp9Var;
        this.d = jb5.Q0();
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

    public final mx2 b(cdh cdhVar, v3g v3gVar, String str) {
        mx2 mx2Var;
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            mfh mfhVar = (mfh) hashMap.get(cdhVar);
            if (mfhVar == null) {
                mfhVar = new mfh(this, cdhVar);
                mfhVar.a.put(v3gVar, v3gVar);
                mx2Var = mfhVar.a(str);
                hashMap.put(cdhVar, mfhVar);
            } else {
                this.c.removeMessages(0, cdhVar);
                if (mfhVar.a.containsKey(v3gVar)) {
                    String cdhVar2 = cdhVar.toString();
                    StringBuilder sb = new StringBuilder(cdhVar2.length() + 81);
                    sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                    sb.append(cdhVar2);
                    throw new IllegalStateException(sb.toString());
                }
                mfhVar.a.put(v3gVar, v3gVar);
                byte b = mfhVar.b;
                if (b == 1) {
                    v3gVar.onServiceConnected(mfhVar.f, mfhVar.d);
                } else if (b == 2) {
                    mx2Var = mfhVar.a(str);
                }
                mx2Var = null;
            }
            if (mfhVar.c) {
                return mx2.f;
            }
            if (mx2Var == null) {
                mx2Var = new mx2(-1, null, null);
            }
            return mx2Var;
        }
    }

    public final void c(String str, String str2, ServiceConnection serviceConnection, boolean z) {
        cdh cdhVar = new cdh(str, str2, z);
        t2h.i(serviceConnection, "ServiceConnection must not be null");
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            mfh mfhVar = (mfh) hashMap.get(cdhVar);
            if (mfhVar == null) {
                String cdhVar2 = cdhVar.toString();
                StringBuilder sb = new StringBuilder(cdhVar2.length() + 50);
                sb.append("Nonexistent connection status for service config: ");
                sb.append(cdhVar2);
                throw new IllegalStateException(sb.toString());
            }
            if (!mfhVar.a.containsKey(serviceConnection)) {
                String cdhVar3 = cdhVar.toString();
                StringBuilder sb2 = new StringBuilder(cdhVar3.length() + 76);
                sb2.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                sb2.append(cdhVar3);
                throw new IllegalStateException(sb2.toString());
            }
            mfhVar.a.remove(serviceConnection);
            if (mfhVar.a.isEmpty()) {
                this.c.sendMessageDelayed(this.c.obtainMessage(0, cdhVar), this.e);
            }
        }
    }
}
