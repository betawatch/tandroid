// default package

import java.io.Serializable;
import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class dwe {
    /* JADX WARN: Removed duplicated region for block: B:30:0x007c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Serializable a(wp4 wp4Var, xp4 xp4Var, gz2 gz2Var) {
        fq4 fq4Var;
        int i;
        sg9 sg9Var;
        Throwable th;
        v06 v06Var;
        CancellationException cancellationException;
        if (gz2Var instanceof fq4) {
            fq4Var = (fq4) gz2Var;
            int i2 = fq4Var.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                fq4Var.c = i2 - TLObject.FLAG_31;
                Object obj = fq4Var.b;
                i = fq4Var.c;
                if (i != 0) {
                    f7f.b(obj);
                    sg9 sg9Var2 = new sg9();
                    try {
                        xp4 hq4Var = new hq4(xp4Var, sg9Var2);
                        fq4Var.a = sg9Var2;
                        fq4Var.c = 1;
                        Object i3 = wp4Var.i(hq4Var, fq4Var);
                        c03 c03Var = c03.a;
                        if (i3 == c03Var) {
                            return c03Var;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        sg9Var = sg9Var2;
                        th = (Throwable) sg9Var.a;
                        if (th == null) {
                        }
                        if (th != null) {
                        }
                    }
                } else {
                    if (i != 1) {
                        bqb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    sg9Var = fq4Var.a;
                    try {
                        f7f.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        th = (Throwable) sg9Var.a;
                        if ((th == null && th.equals(th)) || ((v06Var = (v06) fq4Var.getContext().get(dl5.c)) != null && v06Var.isCancelled() && (cancellationException = v06Var.getCancellationException()) != null && cancellationException.equals(th))) {
                            throw th;
                        }
                        if (th != null) {
                            return th;
                        }
                        if (th instanceof CancellationException) {
                            ute.a(th, th);
                            throw th;
                        }
                        ute.a(th, th);
                        throw th;
                    }
                }
                return null;
            }
        }
        fq4Var = new fq4(gz2Var);
        Object obj2 = fq4Var.b;
        i = fq4Var.c;
        if (i != 0) {
        }
        return null;
    }
}
