// default package

import java.io.Serializable;
import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class pte {
    /* JADX WARN: Removed duplicated region for block: B:30:0x007c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Serializable a(gp4 gp4Var, hp4 hp4Var, xy2 xy2Var) {
        op4 op4Var;
        int i;
        zd9 zd9Var;
        Throwable th;
        cz5 cz5Var;
        CancellationException cancellationException;
        if (xy2Var instanceof op4) {
            op4Var = (op4) xy2Var;
            int i2 = op4Var.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                op4Var.c = i2 - TLObject.FLAG_31;
                Object obj = op4Var.b;
                i = op4Var.c;
                if (i != 0) {
                    j4f.b(obj);
                    zd9 zd9Var2 = new zd9();
                    try {
                        hp4 qp4Var = new qp4(hp4Var, zd9Var2);
                        op4Var.a = zd9Var2;
                        op4Var.c = 1;
                        Object k = gp4Var.k(qp4Var, op4Var);
                        tz2 tz2Var = tz2.a;
                        if (k == tz2Var) {
                            return tz2Var;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        zd9Var = zd9Var2;
                        th = (Throwable) zd9Var.a;
                        if (th == null) {
                        }
                        if (th != null) {
                        }
                    }
                } else {
                    if (i != 1) {
                        knb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    zd9Var = op4Var.a;
                    try {
                        j4f.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        th = (Throwable) zd9Var.a;
                        if ((th == null && th.equals(th)) || ((cz5Var = (cz5) op4Var.getContext().get(lj5.c)) != null && cz5Var.isCancelled() && (cancellationException = cz5Var.getCancellationException()) != null && cancellationException.equals(th))) {
                            throw th;
                        }
                        if (th != null) {
                            return th;
                        }
                        if (th instanceof CancellationException) {
                            gre.a(th, th);
                            throw th;
                        }
                        gre.a(th, th);
                        throw th;
                    }
                }
                return null;
            }
        }
        op4Var = new op4(xy2Var);
        Object obj2 = op4Var.b;
        i = op4Var.c;
        if (i != 0) {
        }
        return null;
    }
}
