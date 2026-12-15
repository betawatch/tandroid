// default package

import java.io.Serializable;
import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class pxe {
    /* JADX WARN: Removed duplicated region for block: B:30:0x007c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Serializable a(hq4 hq4Var, iq4 iq4Var, qz2 qz2Var) {
        qq4 qq4Var;
        int i;
        lh9 lh9Var;
        Throwable th;
        p16 p16Var;
        CancellationException cancellationException;
        if (qz2Var instanceof qq4) {
            qq4Var = (qq4) qz2Var;
            int i2 = qq4Var.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                qq4Var.c = i2 - TLObject.FLAG_31;
                Object obj = qq4Var.b;
                i = qq4Var.c;
                if (i != 0) {
                    q8f.b(obj);
                    lh9 lh9Var2 = new lh9();
                    try {
                        iq4 sq4Var = new sq4(iq4Var, lh9Var2);
                        qq4Var.a = lh9Var2;
                        qq4Var.c = 1;
                        Object g = hq4Var.g(sq4Var, qq4Var);
                        m03 m03Var = m03.a;
                        if (g == m03Var) {
                            return m03Var;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        lh9Var = lh9Var2;
                        th = (Throwable) lh9Var.a;
                        if (th == null) {
                        }
                        if (th != null) {
                        }
                    }
                } else {
                    if (i != 1) {
                        irb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    lh9Var = qq4Var.a;
                    try {
                        q8f.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        th = (Throwable) lh9Var.a;
                        if ((th == null && th.equals(th)) || ((p16Var = (p16) qq4Var.getContext().get(xl5.c)) != null && p16Var.isCancelled() && (cancellationException = p16Var.getCancellationException()) != null && cancellationException.equals(th))) {
                            throw th;
                        }
                        if (th != null) {
                            return th;
                        }
                        if (th instanceof CancellationException) {
                            kve.a(th, th);
                            throw th;
                        }
                        kve.a(th, th);
                        throw th;
                    }
                }
                return null;
            }
        }
        qq4Var = new qq4(qz2Var);
        Object obj2 = qq4Var.b;
        i = qq4Var.c;
        if (i != 0) {
        }
        return null;
    }
}
