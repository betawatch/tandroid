// default package

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.TimerTask;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class uz3 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ uz3(Object obj, byte b) {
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
                bm.f3(new ty3((Object) this, (byte) 4));
                break;
            case 1:
                if (((km6) obj).O != null) {
                    bm.f3(new d86(this, (byte) 14));
                    break;
                }
                break;
            case 2:
                bm.f3(new e38(this, (byte) 8));
                break;
            case 3:
                try {
                    Socket socket = ((ae9) obj).a.a.g;
                    if (socket != null) {
                        socket.close();
                        break;
                    }
                } catch (Throwable unused) {
                    return;
                }
                break;
            default:
                d07 d07Var = (d07) obj;
                ArrayDeque arrayDeque = d07Var.h;
                if (!arrayDeque.isEmpty() && d07Var.k == null && d07Var.b != 0) {
                    ri9 ri9Var = d07Var.c;
                    int[] e = ef1.e(arrayDeque);
                    ri9Var.getClass();
                    z6f.e("Must be called from the main thread.");
                    if (ri9Var.w()) {
                        yod yodVar = new yod(ri9Var, e);
                        ri9.x(yodVar);
                        basePendingResult = yodVar;
                    } else {
                        basePendingResult = ri9.t();
                    }
                    d07Var.k = basePendingResult;
                    basePendingResult.i(new qkf(d07Var, (byte) 1));
                    arrayDeque.clear();
                    break;
                }
                break;
        }
    }
}
