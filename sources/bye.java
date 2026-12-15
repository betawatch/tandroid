// default package

import java.io.Serializable;
import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class bye {
    /* JADX WARN: Removed duplicated region for block: B:30:0x007c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Serializable a(kq4 kq4Var, lq4 lq4Var, qz2 qz2Var) {
        tq4 tq4Var;
        int i;
        ph9 ph9Var;
        Throwable th;
        s16 s16Var;
        CancellationException cancellationException;
        if (qz2Var instanceof tq4) {
            tq4Var = (tq4) qz2Var;
            int i2 = tq4Var.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                tq4Var.c = i2 - TLObject.FLAG_31;
                Object obj = tq4Var.b;
                i = tq4Var.c;
                if (i != 0) {
                    c9f.b(obj);
                    ph9 ph9Var2 = new ph9();
                    try {
                        lq4 vq4Var = new vq4(lq4Var, ph9Var2);
                        tq4Var.a = ph9Var2;
                        tq4Var.c = 1;
                        Object g = kq4Var.g(vq4Var, tq4Var);
                        m03 m03Var = m03.a;
                        if (g == m03Var) {
                            return m03Var;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        ph9Var = ph9Var2;
                        th = (Throwable) ph9Var.a;
                        if (th == null) {
                        }
                        if (th != null) {
                        }
                    }
                } else {
                    if (i != 1) {
                        trb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ph9Var = tq4Var.a;
                    try {
                        c9f.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        th = (Throwable) ph9Var.a;
                        if ((th == null && th.equals(th)) || ((s16Var = (s16) tq4Var.getContext().get(am5.c)) != null && s16Var.isCancelled() && (cancellationException = s16Var.getCancellationException()) != null && cancellationException.equals(th))) {
                            throw th;
                        }
                        if (th != null) {
                            return th;
                        }
                        if (th instanceof CancellationException) {
                            wve.a(th, th);
                            throw th;
                        }
                        wve.a(th, th);
                        throw th;
                    }
                }
                return null;
            }
        }
        tq4Var = new tq4(qz2Var);
        Object obj2 = tq4Var.b;
        i = tq4Var.c;
        if (i != 0) {
        }
        return null;
    }
}
