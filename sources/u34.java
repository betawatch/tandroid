// default package

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.TimerTask;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class u34 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u34(Object obj, byte b) {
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
                an.h3(new g24((Object) this, (byte) 6));
                break;
            case 1:
                if (((ys6) obj).R != null) {
                    an.h3(new m46(this, (byte) 19));
                    break;
                }
                break;
            case 2:
                an.h3(new s28(this, (byte) 16));
                break;
            case 3:
                try {
                    Socket socket = ((pm9) obj).a.a.g;
                    if (socket != null) {
                        socket.close();
                        break;
                    }
                } catch (Throwable unused) {
                    return;
                }
                break;
            default:
                y57 y57Var = (y57) obj;
                ArrayDeque arrayDeque = (ArrayDeque) y57Var.h;
                if (!arrayDeque.isEmpty() && ((BasePendingResult) y57Var.k) == null && y57Var.a != 0) {
                    fr9 fr9Var = (fr9) y57Var.c;
                    int[] e = pg1.e(arrayDeque);
                    fr9Var.getClass();
                    g4h.e("Must be called from the main thread.");
                    if (fr9Var.w()) {
                        plf plfVar = new plf(fr9Var, e);
                        fr9.x(plfVar);
                        basePendingResult = plfVar;
                    } else {
                        basePendingResult = fr9.t();
                    }
                    y57Var.k = basePendingResult;
                    basePendingResult.i(new ehh(y57Var, (byte) 1));
                    arrayDeque.clear();
                    break;
                }
                break;
        }
    }
}
