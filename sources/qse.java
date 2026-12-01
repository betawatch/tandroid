// default package

import java.io.Serializable;
import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class qse {
    /* JADX WARN: Removed duplicated region for block: B:30:0x007c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Serializable a(mo4 mo4Var, no4 no4Var, dy2 dy2Var) {
        uo4 uo4Var;
        int i;
        id9 id9Var;
        Throwable th;
        hy5 hy5Var;
        CancellationException cancellationException;
        if (dy2Var instanceof uo4) {
            uo4Var = (uo4) dy2Var;
            int i2 = uo4Var.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                uo4Var.c = i2 - TLObject.FLAG_31;
                Object obj = uo4Var.b;
                i = uo4Var.c;
                if (i != 0) {
                    l3f.b(obj);
                    id9 id9Var2 = new id9();
                    try {
                        no4 wo4Var = new wo4(no4Var, id9Var2);
                        uo4Var.a = id9Var2;
                        uo4Var.c = 1;
                        Object k = mo4Var.k(wo4Var, uo4Var);
                        zy2 zy2Var = zy2.a;
                        if (k == zy2Var) {
                            return zy2Var;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        id9Var = id9Var2;
                        th = (Throwable) id9Var.a;
                        if (th == null) {
                        }
                        if (th != null) {
                        }
                    }
                } else {
                    if (i != 1) {
                        qmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    id9Var = uo4Var.a;
                    try {
                        l3f.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        th = (Throwable) id9Var.a;
                        if ((th == null && th.equals(th)) || ((hy5Var = (hy5) uo4Var.getContext().get(qi5.c)) != null && hy5Var.isCancelled() && (cancellationException = hy5Var.getCancellationException()) != null && cancellationException.equals(th))) {
                            throw th;
                        }
                        if (th != null) {
                            return th;
                        }
                        if (th instanceof CancellationException) {
                            hqe.a(th, th);
                            throw th;
                        }
                        hqe.a(th, th);
                        throw th;
                    }
                }
                return null;
            }
        }
        uo4Var = new uo4(dy2Var);
        Object obj2 = uo4Var.b;
        i = uo4Var.c;
        if (i != 0) {
        }
        return null;
    }
}
