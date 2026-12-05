// default package

import java.io.Serializable;
import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class fve {
    /* JADX WARN: Removed duplicated region for block: B:30:0x007c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Serializable a(op4 op4Var, pp4 pp4Var, wy2 wy2Var) {
        wp4 wp4Var;
        int i;
        ef9 ef9Var;
        Throwable th;
        mz5 mz5Var;
        CancellationException cancellationException;
        if (wy2Var instanceof wp4) {
            wp4Var = (wp4) wy2Var;
            int i2 = wp4Var.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                wp4Var.c = i2 - TLObject.FLAG_31;
                Object obj = wp4Var.b;
                i = wp4Var.c;
                if (i != 0) {
                    e6f.b(obj);
                    ef9 ef9Var2 = new ef9();
                    try {
                        pp4 yp4Var = new yp4(pp4Var, ef9Var2);
                        wp4Var.a = ef9Var2;
                        wp4Var.c = 1;
                        Object k = op4Var.k(yp4Var, wp4Var);
                        sz2 sz2Var = sz2.a;
                        if (k == sz2Var) {
                            return sz2Var;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        ef9Var = ef9Var2;
                        th = (Throwable) ef9Var.a;
                        if (th == null) {
                        }
                        if (th != null) {
                        }
                    }
                } else {
                    if (i != 1) {
                        xob.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ef9Var = wp4Var.a;
                    try {
                        e6f.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        th = (Throwable) ef9Var.a;
                        if ((th == null && th.equals(th)) || ((mz5Var = (mz5) wp4Var.getContext().get(tj5.c)) != null && mz5Var.isCancelled() && (cancellationException = mz5Var.getCancellationException()) != null && cancellationException.equals(th))) {
                            throw th;
                        }
                        if (th != null) {
                            return th;
                        }
                        if (th instanceof CancellationException) {
                            wse.a(th, th);
                            throw th;
                        }
                        wse.a(th, th);
                        throw th;
                    }
                }
                return null;
            }
        }
        wp4Var = new wp4(wy2Var);
        Object obj2 = wp4Var.b;
        i = wp4Var.c;
        if (i != 0) {
        }
        return null;
    }
}
