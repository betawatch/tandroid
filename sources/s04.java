// default package

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.TimerTask;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class s04 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s04(Object obj, byte b) {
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
                nm.h3(new xy3((Object) this, (byte) 8));
                break;
            case 1:
                if (((mn6) obj).R != null) {
                    nm.h3(new yy5(this, (byte) 23));
                    break;
                }
                break;
            case 2:
                nm.h3(new kv7(this, (byte) 20));
                break;
            case 3:
                try {
                    Socket socket = ((gf9) obj).a.a.g;
                    if (socket != null) {
                        socket.close();
                        break;
                    }
                } catch (Throwable unused) {
                    return;
                }
                break;
            default:
                h07 h07Var = (h07) obj;
                ArrayDeque arrayDeque = (ArrayDeque) h07Var.h;
                if (!arrayDeque.isEmpty() && ((BasePendingResult) h07Var.k) == null && h07Var.a != 0) {
                    sj9 sj9Var = (sj9) h07Var.c;
                    int[] e = hf1.e(arrayDeque);
                    sj9Var.getClass();
                    ryh.e("Must be called from the main thread.");
                    if (sj9Var.w()) {
                        rfg rfgVar = new rfg(sj9Var, e);
                        sj9.x(rfgVar);
                        basePendingResult = rfgVar;
                    } else {
                        basePendingResult = sj9.t();
                    }
                    h07Var.k = basePendingResult;
                    basePendingResult.i(new fbi(h07Var, (byte) 1));
                    arrayDeque.clear();
                    break;
                }
                break;
        }
    }
}
