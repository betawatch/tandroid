// default package

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class n0g {
    public static final Object g = new Object();
    public static n0g h;
    public static HandlerThread i;
    public final HashMap a = new HashMap();
    public final Context b;
    public volatile rp9 c;
    public final ob5 d;
    public final short e;
    public final int f;

    public n0g(Context context, Looper looper) {
        kwf kwfVar = new kwf(this, (byte) 1);
        this.b = context.getApplicationContext();
        rp9 rp9Var = new rp9(looper, kwfVar);
        Looper.getMainLooper();
        this.c = rp9Var;
        this.d = ob5.y();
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

    public final tx2 b(buf bufVar, vke vkeVar, String str) {
        tx2 tx2Var;
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            mwf mwfVar = (mwf) hashMap.get(bufVar);
            if (mwfVar == null) {
                mwfVar = new mwf(this, bufVar);
                mwfVar.a.put(vkeVar, vkeVar);
                tx2Var = mwfVar.a(str);
                hashMap.put(bufVar, mwfVar);
            } else {
                this.c.removeMessages(0, bufVar);
                if (mwfVar.a.containsKey(vkeVar)) {
                    String bufVar2 = bufVar.toString();
                    StringBuilder sb = new StringBuilder(bufVar2.length() + 81);
                    sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                    sb.append(bufVar2);
                    throw new IllegalStateException(sb.toString());
                }
                mwfVar.a.put(vkeVar, vkeVar);
                byte b = mwfVar.b;
                if (b == 1) {
                    vkeVar.onServiceConnected(mwfVar.f, mwfVar.d);
                } else if (b == 2) {
                    tx2Var = mwfVar.a(str);
                }
                tx2Var = null;
            }
            if (mwfVar.c) {
                return tx2.f;
            }
            if (tx2Var == null) {
                tx2Var = new tx2(-1, null, null);
            }
            return tx2Var;
        }
    }

    public final void c(String str, String str2, ServiceConnection serviceConnection, boolean z) {
        buf bufVar = new buf(str, str2, z);
        rjf.i(serviceConnection, "ServiceConnection must not be null");
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            mwf mwfVar = (mwf) hashMap.get(bufVar);
            if (mwfVar == null) {
                String bufVar2 = bufVar.toString();
                StringBuilder sb = new StringBuilder(bufVar2.length() + 50);
                sb.append("Nonexistent connection status for service config: ");
                sb.append(bufVar2);
                throw new IllegalStateException(sb.toString());
            }
            if (!mwfVar.a.containsKey(serviceConnection)) {
                String bufVar3 = bufVar.toString();
                StringBuilder sb2 = new StringBuilder(bufVar3.length() + 76);
                sb2.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                sb2.append(bufVar3);
                throw new IllegalStateException(sb2.toString());
            }
            mwfVar.a.remove(serviceConnection);
            if (mwfVar.a.isEmpty()) {
                this.c.sendMessageDelayed(this.c.obtainMessage(0, bufVar), this.e);
            }
        }
    }
}
