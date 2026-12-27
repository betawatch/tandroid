// default package

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.TimerTask;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class t34 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ t34(Object obj, byte b) {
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
                an.h3(new f24((Object) this, (byte) 6));
                break;
            case 1:
                if (((ws6) obj).R != null) {
                    an.h3(new k46(this, (byte) 19));
                    break;
                }
                break;
            case 2:
                an.h3(new e28(this, (byte) 16));
                break;
            case 3:
                try {
                    Socket socket = ((ql9) obj).a.a.g;
                    if (socket != null) {
                        socket.close();
                        break;
                    }
                } catch (Throwable unused) {
                    return;
                }
                break;
            default:
                k57 k57Var = (k57) obj;
                ArrayDeque arrayDeque = (ArrayDeque) k57Var.h;
                if (!arrayDeque.isEmpty() && ((BasePendingResult) k57Var.k) == null && k57Var.a != 0) {
                    gq9 gq9Var = (gq9) k57Var.c;
                    int[] e = og1.e(arrayDeque);
                    gq9Var.getClass();
                    t2h.e("Must be called from the main thread.");
                    if (gq9Var.w()) {
                        akf akfVar = new akf(gq9Var, e);
                        gq9.x(akfVar);
                        basePendingResult = akfVar;
                    } else {
                        basePendingResult = gq9.t();
                    }
                    k57Var.k = basePendingResult;
                    basePendingResult.i(new pfh(k57Var, (byte) 1));
                    arrayDeque.clear();
                    break;
                }
                break;
        }
    }
}
