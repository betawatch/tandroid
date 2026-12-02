// default package

import java.io.Serializable;
import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class rse {
    /* JADX WARN: Removed duplicated region for block: B:30:0x007c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Serializable a(lo4 lo4Var, mo4 mo4Var, dy2 dy2Var) {
        to4 to4Var;
        int i;
        jd9 jd9Var;
        Throwable th;
        gy5 gy5Var;
        CancellationException cancellationException;
        if (dy2Var instanceof to4) {
            to4Var = (to4) dy2Var;
            int i2 = to4Var.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                to4Var.c = i2 - TLObject.FLAG_31;
                Object obj = to4Var.b;
                i = to4Var.c;
                if (i != 0) {
                    m3f.b(obj);
                    jd9 jd9Var2 = new jd9();
                    try {
                        mo4 vo4Var = new vo4(mo4Var, jd9Var2);
                        to4Var.a = jd9Var2;
                        to4Var.c = 1;
                        Object k = lo4Var.k(vo4Var, to4Var);
                        zy2 zy2Var = zy2.a;
                        if (k == zy2Var) {
                            return zy2Var;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        jd9Var = jd9Var2;
                        th = (Throwable) jd9Var.a;
                        if (th == null) {
                        }
                        if (th != null) {
                        }
                    }
                } else {
                    if (i != 1) {
                        rmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jd9Var = to4Var.a;
                    try {
                        m3f.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        th = (Throwable) jd9Var.a;
                        if ((th == null && th.equals(th)) || ((gy5Var = (gy5) to4Var.getContext().get(pi5.c)) != null && gy5Var.isCancelled() && (cancellationException = gy5Var.getCancellationException()) != null && cancellationException.equals(th))) {
                            throw th;
                        }
                        if (th != null) {
                            return th;
                        }
                        if (th instanceof CancellationException) {
                            iqe.a(th, th);
                            throw th;
                        }
                        iqe.a(th, th);
                        throw th;
                    }
                }
                return null;
            }
        }
        to4Var = new to4(dy2Var);
        Object obj2 = to4Var.b;
        i = to4Var.c;
        if (i != 0) {
        }
        return null;
    }
}
