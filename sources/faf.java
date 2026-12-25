// default package

import java.io.Serializable;
import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class faf {
    /* JADX WARN: Removed duplicated region for block: B:30:0x007c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Serializable a(gv4 gv4Var, hv4 hv4Var, v13 v13Var) {
        ov4 ov4Var;
        int i;
        fp9 fp9Var;
        Throwable th;
        e86 e86Var;
        CancellationException cancellationException;
        if (v13Var instanceof ov4) {
            ov4Var = (ov4) v13Var;
            int i2 = ov4Var.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ov4Var.c = i2 - TLObject.FLAG_31;
                Object obj = ov4Var.b;
                i = ov4Var.c;
                if (i != 0) {
                    blf.b(obj);
                    fp9 fp9Var2 = new fp9();
                    try {
                        hv4 qv4Var = new qv4(hv4Var, fp9Var2);
                        ov4Var.a = fp9Var2;
                        ov4Var.c = 1;
                        Object e = gv4Var.e(qv4Var, ov4Var);
                        r23 r23Var = r23.a;
                        if (e == r23Var) {
                            return r23Var;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fp9Var = fp9Var2;
                        th = (Throwable) fp9Var.a;
                        if (th == null) {
                        }
                        if (th != null) {
                        }
                    }
                } else {
                    if (i != 1) {
                        qac.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fp9Var = ov4Var.a;
                    try {
                        blf.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        th = (Throwable) fp9Var.a;
                        if ((th == null && th.equals(th)) || ((e86Var = (e86) ov4Var.getContext().get(zt7.b)) != null && e86Var.isCancelled() && (cancellationException = e86Var.getCancellationException()) != null && cancellationException.equals(th))) {
                            throw th;
                        }
                        if (th != null) {
                            return th;
                        }
                        if (th instanceof CancellationException) {
                            b8f.a(th, th);
                            throw th;
                        }
                        b8f.a(th, th);
                        throw th;
                    }
                }
                return null;
            }
        }
        ov4Var = new ov4(v13Var);
        Object obj2 = ov4Var.b;
        i = ov4Var.c;
        if (i != 0) {
        }
        return null;
    }
}
