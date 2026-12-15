// default package

import java.io.Serializable;
import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class dye {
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
        rh9 rh9Var;
        Throwable th;
        u16 u16Var;
        CancellationException cancellationException;
        if (qz2Var instanceof tq4) {
            tq4Var = (tq4) qz2Var;
            int i2 = tq4Var.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                tq4Var.c = i2 - TLObject.FLAG_31;
                Object obj = tq4Var.b;
                i = tq4Var.c;
                if (i != 0) {
                    e9f.b(obj);
                    rh9 rh9Var2 = new rh9();
                    try {
                        lq4 vq4Var = new vq4(lq4Var, rh9Var2);
                        tq4Var.a = rh9Var2;
                        tq4Var.c = 1;
                        Object g = kq4Var.g(vq4Var, tq4Var);
                        m03 m03Var = m03.a;
                        if (g == m03Var) {
                            return m03Var;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        rh9Var = rh9Var2;
                        th = (Throwable) rh9Var.a;
                        if (th == null) {
                        }
                        if (th != null) {
                        }
                    }
                } else {
                    if (i != 1) {
                        vrb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    rh9Var = tq4Var.a;
                    try {
                        e9f.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        th = (Throwable) rh9Var.a;
                        if ((th == null && th.equals(th)) || ((u16Var = (u16) tq4Var.getContext().get(cm5.c)) != null && u16Var.isCancelled() && (cancellationException = u16Var.getCancellationException()) != null && cancellationException.equals(th))) {
                            throw th;
                        }
                        if (th != null) {
                            return th;
                        }
                        if (th instanceof CancellationException) {
                            yve.a(th, th);
                            throw th;
                        }
                        yve.a(th, th);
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
