// default package

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.TimerTask;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ox3 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ox3(Object obj, byte b) {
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
                pm.h3(new mw3((Object) this, (byte) 5));
                break;
            case 1:
                if (((qh6) obj).R != null) {
                    pm.h3(new rw5(this, (byte) 19));
                    break;
                }
                break;
            case 2:
                try {
                    Socket socket = ((f69) obj).a.a.g;
                    if (socket != null) {
                        socket.close();
                        break;
                    }
                } catch (Throwable unused) {
                    return;
                }
                break;
            default:
                cu6 cu6Var = (cu6) obj;
                ArrayDeque arrayDeque = (ArrayDeque) cu6Var.h;
                if (!arrayDeque.isEmpty() && ((BasePendingResult) cu6Var.k) == null && cu6Var.a != 0) {
                    pa9 pa9Var = (pa9) cu6Var.c;
                    int[] e = me1.e(arrayDeque);
                    pa9Var.getClass();
                    c7i.e("Must be called from the main thread.");
                    if (pa9Var.w()) {
                        bng bngVar = new bng(pa9Var, e);
                        pa9.x(bngVar);
                        basePendingResult = bngVar;
                    } else {
                        basePendingResult = pa9.t();
                    }
                    cu6Var.k = basePendingResult;
                    basePendingResult.i(new mii(cu6Var, (byte) 1));
                    arrayDeque.clear();
                    break;
                }
                break;
        }
    }
}
