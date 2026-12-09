// default package

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.TimerTask;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class iz3 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ iz3(Object obj, byte b) {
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
                bm.f3(new ux3((Object) this, (byte) 6));
                break;
            case 1:
                if (((pl6) obj).O != null) {
                    bm.f3(new l66(this, (byte) 15));
                    break;
                }
                break;
            case 2:
                bm.f3(new o28(this, (byte) 8));
                break;
            case 3:
                try {
                    Socket socket = ((hd9) obj).a.a.g;
                    if (socket != null) {
                        socket.close();
                        break;
                    }
                } catch (Throwable unused) {
                    return;
                }
                break;
            default:
                uz6 uz6Var = (uz6) obj;
                ArrayDeque arrayDeque = uz6Var.h;
                if (!arrayDeque.isEmpty() && uz6Var.k == null && uz6Var.b != 0) {
                    yh9 yh9Var = uz6Var.c;
                    int[] e = bf1.e(arrayDeque);
                    yh9Var.getClass();
                    o5f.e("Must be called from the main thread.");
                    if (yh9Var.w()) {
                        nnd nndVar = new nnd(yh9Var, e);
                        yh9.x(nndVar);
                        basePendingResult = nndVar;
                    } else {
                        basePendingResult = yh9.t();
                    }
                    uz6Var.k = basePendingResult;
                    basePendingResult.i(new gjf(uz6Var, (byte) 1));
                    arrayDeque.clear();
                    break;
                }
                break;
        }
    }
}
