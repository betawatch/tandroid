// default package

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.TimerTask;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class fy3 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fy3(Object obj, byte b) {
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
                gl.d3(new px3((Object) this, (byte) 3));
                break;
            case 1:
                if (((aj6) obj).O != null) {
                    gl.d3(new ac6(this, (byte) 9));
                    break;
                }
                break;
            case 2:
                gl.d3(new gg7(this, (byte) 27));
                break;
            case 3:
                try {
                    Socket socket = ((s99) obj).a.a.g;
                    if (socket != null) {
                        socket.close();
                        break;
                    }
                } catch (Throwable unused) {
                    return;
                }
                break;
            default:
                gx6 gx6Var = (gx6) obj;
                ArrayDeque arrayDeque = gx6Var.h;
                if (!arrayDeque.isEmpty() && gx6Var.k == null && gx6Var.b != 0) {
                    oe9 oe9Var = gx6Var.c;
                    int[] e = ee1.e(arrayDeque);
                    oe9Var.getClass();
                    w1f.e("Must be called from the main thread.");
                    if (oe9Var.w()) {
                        zjd zjdVar = new zjd(oe9Var, e);
                        oe9.x(zjdVar);
                        basePendingResult = zjdVar;
                    } else {
                        basePendingResult = oe9.t();
                    }
                    gx6Var.k = basePendingResult;
                    basePendingResult.i(new sff(gx6Var, (byte) 1));
                    arrayDeque.clear();
                    break;
                }
                break;
        }
    }
}
