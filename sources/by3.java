// default package

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.TimerTask;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class by3 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ by3(Object obj, byte b) {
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
                hm.c3(new zw3((Object) this, (byte) 4));
                break;
            case 1:
                if (((th6) obj).O != null) {
                    hm.c3(new z76(this, (byte) 11));
                    break;
                }
                break;
            case 2:
                hm.c3(new c97(this, (byte) 27));
                break;
            case 3:
                try {
                    Socket socket = ((r79) obj).a.a.g;
                    if (socket != null) {
                        socket.close();
                        break;
                    }
                } catch (Throwable unused) {
                    return;
                }
                break;
            default:
                zv6 zv6Var = (zv6) obj;
                ArrayDeque arrayDeque = zv6Var.h;
                if (!arrayDeque.isEmpty() && zv6Var.k == null && zv6Var.b != 0) {
                    nc9 nc9Var = zv6Var.c;
                    int[] e = re1.e(arrayDeque);
                    nc9Var.getClass();
                    hze.e("Must be called from the main thread.");
                    if (nc9Var.w()) {
                        qhd qhdVar = new qhd(nc9Var, e);
                        nc9.x(qhdVar);
                        basePendingResult = qhdVar;
                    } else {
                        basePendingResult = nc9.t();
                    }
                    zv6Var.k = basePendingResult;
                    basePendingResult.i(new kdf(zv6Var, (byte) 1));
                    arrayDeque.clear();
                    break;
                }
                break;
        }
    }
}
