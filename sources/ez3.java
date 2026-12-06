// default package

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.TimerTask;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ez3 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ez3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        BasePendingResult basePendingResult;
        byte b = this.a;
        byte b2 = 4;
        Object obj = this.b;
        switch (b) {
            case 0:
                ul.e3(new dy3(this, b2));
                break;
            case 1:
                if (((kk6) obj).O != null) {
                    ul.e3(new pa6(this, (byte) 11));
                    break;
                }
                break;
            case 2:
                ul.e3(new k58(this, b2));
                break;
            case 3:
                try {
                    Socket socket = ((cc9) obj).a.a.g;
                    if (socket != null) {
                        socket.close();
                        break;
                    }
                } catch (Throwable unused) {
                    return;
                }
                break;
            default:
                py6 py6Var = (py6) obj;
                ArrayDeque arrayDeque = py6Var.h;
                if (!arrayDeque.isEmpty() && py6Var.k == null && py6Var.b != 0) {
                    vg9 vg9Var = py6Var.c;
                    int[] e = we1.e(arrayDeque);
                    vg9Var.getClass();
                    r4f.e("Must be called from the main thread.");
                    if (vg9Var.w()) {
                        umd umdVar = new umd(vg9Var, e);
                        vg9.x(umdVar);
                        basePendingResult = umdVar;
                    } else {
                        basePendingResult = vg9.t();
                    }
                    py6Var.k = basePendingResult;
                    basePendingResult.i(new nif(py6Var, (byte) 1));
                    arrayDeque.clear();
                    break;
                }
                break;
        }
    }
}
