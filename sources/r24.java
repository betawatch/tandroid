// default package

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.TimerTask;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class r24 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ r24(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        BasePendingResult basePendingResult;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                cm.f3(new b24((Object) this, (byte) 3));
                break;
            case 1:
                if (((ur6) obj).R != null) {
                    cm.f3(new nd6(this, (byte) 13));
                    break;
                }
                break;
            case 2:
                cm.f3(new p88(this, (byte) 10));
                break;
            case 3:
                try {
                    Socket socket = ((bl9) obj).a.a.g;
                    if (socket != null) {
                        socket.close();
                        break;
                    }
                } catch (Throwable unused) {
                    return;
                }
                break;
            default:
                t47 t47Var = (t47) obj;
                ArrayDeque arrayDeque = (ArrayDeque) t47Var.h;
                if (!arrayDeque.isEmpty() && ((BasePendingResult) t47Var.k) == null && t47Var.a != 0) {
                    tp9 tp9Var = (tp9) t47Var.c;
                    int[] e = vf1.e(arrayDeque);
                    tp9Var.getClass();
                    mif.e("Must be called from the main thread.");
                    if (tp9Var.w()) {
                        uzd uzdVar = new uzd(tp9Var, e);
                        tp9.x(uzdVar);
                        basePendingResult = uzdVar;
                    } else {
                        basePendingResult = tp9.t();
                    }
                    t47Var.k = basePendingResult;
                    basePendingResult.i(new lvf(t47Var, (byte) 1));
                    arrayDeque.clear();
                    break;
                }
                break;
        }
    }
}
