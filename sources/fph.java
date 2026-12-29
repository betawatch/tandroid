// default package

import java.io.Serializable;
import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class fph {
    /* JADX WARN: Removed duplicated region for block: B:30:0x007c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Serializable a(fr4 fr4Var, gr4 gr4Var, wy2 wy2Var) {
        nr4 nr4Var;
        int i;
        mi9 mi9Var;
        Throwable th;
        i26 i26Var;
        CancellationException cancellationException;
        if (wy2Var instanceof nr4) {
            nr4Var = (nr4) wy2Var;
            int i2 = nr4Var.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                nr4Var.c = i2 - TLObject.FLAG_31;
                Object obj = nr4Var.b;
                i = nr4Var.c;
                if (i != 0) {
                    wzh.b(obj);
                    mi9 mi9Var2 = new mi9();
                    try {
                        gr4 pr4Var = new pr4(gr4Var, mi9Var2);
                        nr4Var.a = mi9Var2;
                        nr4Var.c = 1;
                        Object f = fr4Var.f(pr4Var, nr4Var);
                        sz2 sz2Var = sz2.a;
                        if (f == sz2Var) {
                            return sz2Var;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        mi9Var = mi9Var2;
                        th = (Throwable) mi9Var.a;
                        if (th == null) {
                        }
                        if (th != null) {
                        }
                    }
                } else {
                    if (i != 1) {
                        rfe.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mi9Var = nr4Var.a;
                    try {
                        wzh.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        th = (Throwable) mi9Var.a;
                        if ((th == null && th.equals(th)) || ((i26Var = (i26) nr4Var.getContext().get(lo7.b)) != null && i26Var.isCancelled() && (cancellationException = i26Var.getCancellationException()) != null && cancellationException.equals(th))) {
                            throw th;
                        }
                        if (th != null) {
                            return th;
                        }
                        if (th instanceof CancellationException) {
                            unh.a(th, th);
                            throw th;
                        }
                        unh.a(th, th);
                        throw th;
                    }
                }
                return null;
            }
        }
        nr4Var = new nr4(wy2Var);
        Object obj2 = nr4Var.b;
        i = nr4Var.c;
        if (i != 0) {
        }
        return null;
    }
}
