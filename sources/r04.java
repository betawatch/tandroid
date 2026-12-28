// default package

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.TimerTask;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class r04 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ r04(Object obj, byte b) {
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
                nm.h3(new wy3((Object) this, (byte) 8));
                break;
            case 1:
                if (((qm6) obj).R != null) {
                    nm.h3(new xy5(this, (byte) 21));
                    break;
                }
                break;
            case 2:
                nm.h3(new su7(this, (byte) 18));
                break;
            case 3:
                try {
                    Socket socket = ((od9) obj).a.a.g;
                    if (socket != null) {
                        socket.close();
                        break;
                    }
                } catch (Throwable unused) {
                    return;
                }
                break;
            default:
                az6 az6Var = (az6) obj;
                ArrayDeque arrayDeque = (ArrayDeque) az6Var.h;
                if (!arrayDeque.isEmpty() && ((BasePendingResult) az6Var.k) == null && az6Var.a != 0) {
                    ai9 ai9Var = (ai9) az6Var.c;
                    int[] e = gf1.e(arrayDeque);
                    ai9Var.getClass();
                    dvh.e("Must be called from the main thread.");
                    if (ai9Var.w()) {
                        xbg xbgVar = new xbg(ai9Var, e);
                        ai9.x(xbgVar);
                        basePendingResult = xbgVar;
                    } else {
                        basePendingResult = ai9.t();
                    }
                    az6Var.k = basePendingResult;
                    basePendingResult.i(new m7i(az6Var, (byte) 1));
                    arrayDeque.clear();
                    break;
                }
                break;
        }
    }
}
