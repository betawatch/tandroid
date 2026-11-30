// default package

import java.io.Serializable;
import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class ire {
    /* JADX WARN: Removed duplicated region for block: B:30:0x007c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Serializable a(on4 on4Var, pn4 pn4Var, kx2 kx2Var) {
        xn4 xn4Var;
        int i;
        ec9 ec9Var;
        Throwable th;
        ix5 ix5Var;
        CancellationException cancellationException;
        if (kx2Var instanceof xn4) {
            xn4Var = (xn4) kx2Var;
            int i2 = xn4Var.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                xn4Var.c = i2 - TLObject.FLAG_31;
                Object obj = xn4Var.b;
                i = xn4Var.c;
                if (i != 0) {
                    e2f.b(obj);
                    ec9 ec9Var2 = new ec9();
                    try {
                        pn4 zn4Var = new zn4(pn4Var, ec9Var2);
                        xn4Var.a = ec9Var2;
                        xn4Var.c = 1;
                        Object j = on4Var.j(zn4Var, xn4Var);
                        gy2 gy2Var = gy2.a;
                        if (j == gy2Var) {
                            return gy2Var;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        ec9Var = ec9Var2;
                        th = (Throwable) ec9Var.a;
                        if (th == null) {
                        }
                        if (th != null) {
                        }
                    }
                } else {
                    if (i != 1) {
                        llb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ec9Var = xn4Var.a;
                    try {
                        e2f.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        th = (Throwable) ec9Var.a;
                        if ((th == null && th.equals(th)) || ((ix5Var = (ix5) xn4Var.getContext().get(sh5.c)) != null && ix5Var.isCancelled() && (cancellationException = ix5Var.getCancellationException()) != null && cancellationException.equals(th))) {
                            throw th;
                        }
                        if (th != null) {
                            return th;
                        }
                        if (th instanceof CancellationException) {
                            epe.a(th, th);
                            throw th;
                        }
                        epe.a(th, th);
                        throw th;
                    }
                }
                return null;
            }
        }
        xn4Var = new xn4(kx2Var);
        Object obj2 = xn4Var.b;
        i = xn4Var.c;
        if (i != 0) {
        }
        return null;
    }
}
