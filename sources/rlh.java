// default package

import java.io.Serializable;
import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class rlh {
    /* JADX WARN: Removed duplicated region for block: B:30:0x007c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Serializable a(er4 er4Var, fr4 fr4Var, uy2 uy2Var) {
        mr4 mr4Var;
        int i;
        ug9 ug9Var;
        Throwable th;
        h26 h26Var;
        CancellationException cancellationException;
        if (uy2Var instanceof mr4) {
            mr4Var = (mr4) uy2Var;
            int i2 = mr4Var.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                mr4Var.c = i2 - TLObject.FLAG_31;
                Object obj = mr4Var.b;
                i = mr4Var.c;
                if (i != 0) {
                    gwh.b(obj);
                    ug9 ug9Var2 = new ug9();
                    try {
                        fr4 or4Var = new or4(fr4Var, ug9Var2);
                        mr4Var.a = ug9Var2;
                        mr4Var.c = 1;
                        Object f = er4Var.f(or4Var, mr4Var);
                        qz2 qz2Var = qz2.a;
                        if (f == qz2Var) {
                            return qz2Var;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        ug9Var = ug9Var2;
                        th = (Throwable) ug9Var.a;
                        if (th == null) {
                        }
                        if (th != null) {
                        }
                    }
                } else {
                    if (i != 1) {
                        vce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ug9Var = mr4Var.a;
                    try {
                        gwh.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        th = (Throwable) ug9Var.a;
                        if ((th == null && th.equals(th)) || ((h26Var = (h26) mr4Var.getContext().get(gn7.b)) != null && h26Var.isCancelled() && (cancellationException = h26Var.getCancellationException()) != null && cancellationException.equals(th))) {
                            throw th;
                        }
                        if (th != null) {
                            return th;
                        }
                        if (th instanceof CancellationException) {
                            dkh.a(th, th);
                            throw th;
                        }
                        dkh.a(th, th);
                        throw th;
                    }
                }
                return null;
            }
        }
        mr4Var = new mr4(uy2Var);
        Object obj2 = mr4Var.b;
        i = mr4Var.c;
        if (i != 0) {
        }
        return null;
    }
}
