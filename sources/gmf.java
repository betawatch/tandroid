// default package

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class gmf {
    public static final Object g = new Object();
    public static gmf h;
    public static HandlerThread i;
    public final HashMap a = new HashMap();
    public final Context b;
    public volatile qf9 c;
    public final p35 d;
    public final short e;
    public final int f;

    public gmf(Context context, Looper looper) {
        cif cifVar = new cif(this, (byte) 1);
        this.b = context.getApplicationContext();
        qf9 qf9Var = new qf9(looper, cifVar);
        Looper.getMainLooper();
        this.c = qf9Var;
        this.d = p35.N();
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

    public final su2 b(uff uffVar, l6e l6eVar, String str) {
        su2 su2Var;
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            eif eifVar = (eif) hashMap.get(uffVar);
            if (eifVar == null) {
                eifVar = new eif(this, uffVar);
                eifVar.a.put(l6eVar, l6eVar);
                su2Var = eifVar.a(str);
                hashMap.put(uffVar, eifVar);
            } else {
                this.c.removeMessages(0, uffVar);
                if (eifVar.a.containsKey(l6eVar)) {
                    String uffVar2 = uffVar.toString();
                    StringBuilder sb = new StringBuilder(uffVar2.length() + 81);
                    sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                    sb.append(uffVar2);
                    throw new IllegalStateException(sb.toString());
                }
                eifVar.a.put(l6eVar, l6eVar);
                byte b = eifVar.b;
                if (b == 1) {
                    l6eVar.onServiceConnected(eifVar.f, eifVar.d);
                } else if (b == 2) {
                    su2Var = eifVar.a(str);
                }
                su2Var = null;
            }
            if (eifVar.c) {
                return su2.f;
            }
            if (su2Var == null) {
                su2Var = new su2(-1, null, null);
            }
            return su2Var;
        }
    }

    public final void c(String str, String str2, ServiceConnection serviceConnection, boolean z) {
        uff uffVar = new uff(str, str2, z);
        n4f.i(serviceConnection, "ServiceConnection must not be null");
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            eif eifVar = (eif) hashMap.get(uffVar);
            if (eifVar == null) {
                String uffVar2 = uffVar.toString();
                StringBuilder sb = new StringBuilder(uffVar2.length() + 50);
                sb.append("Nonexistent connection status for service config: ");
                sb.append(uffVar2);
                throw new IllegalStateException(sb.toString());
            }
            if (!eifVar.a.containsKey(serviceConnection)) {
                String uffVar3 = uffVar.toString();
                StringBuilder sb2 = new StringBuilder(uffVar3.length() + 76);
                sb2.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                sb2.append(uffVar3);
                throw new IllegalStateException(sb2.toString());
            }
            eifVar.a.remove(serviceConnection);
            if (eifVar.a.isEmpty()) {
                this.c.sendMessageDelayed(this.c.obtainMessage(0, uffVar), this.e);
            }
        }
    }
}
