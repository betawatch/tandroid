// default package

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.TimerTask;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class hx3 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hx3(Object obj, byte b) {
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
                hl.d3(new xw3((Object) this, (byte) 2));
                break;
            case 1:
                if (((ci6) obj).O != null) {
                    hl.d3(new hb6(this, (byte) 8));
                    break;
                }
                break;
            case 2:
                hl.d3(new qg7(this, (byte) 26));
                break;
            case 3:
                try {
                    Socket socket = ((q89) obj).a.a.g;
                    if (socket != null) {
                        socket.close();
                        break;
                    }
                } catch (Throwable unused) {
                    return;
                }
                break;
            default:
                iw6 iw6Var = (iw6) obj;
                ArrayDeque arrayDeque = iw6Var.h;
                if (!arrayDeque.isEmpty() && iw6Var.k == null && iw6Var.b != 0) {
                    kd9 kd9Var = iw6Var.c;
                    int[] e = sd1.e(arrayDeque);
                    kd9Var.getClass();
                    r0f.e("Must be called from the main thread.");
                    if (kd9Var.w()) {
                        wid widVar = new wid(kd9Var, e);
                        kd9.x(widVar);
                        basePendingResult = widVar;
                    } else {
                        basePendingResult = kd9.t();
                    }
                    iw6Var.k = basePendingResult;
                    basePendingResult.i(new qef(iw6Var, (byte) 1));
                    arrayDeque.clear();
                    break;
                }
                break;
        }
    }
}
