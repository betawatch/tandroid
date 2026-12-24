// default package

import java.io.Serializable;
import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class lbf {
    /* JADX WARN: Removed duplicated region for block: B:30:0x007c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Serializable a(iv4 iv4Var, jv4 jv4Var, x13 x13Var) {
        qv4 qv4Var;
        int i;
        fq9 fq9Var;
        Throwable th;
        h86 h86Var;
        CancellationException cancellationException;
        if (x13Var instanceof qv4) {
            qv4Var = (qv4) x13Var;
            int i2 = qv4Var.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                qv4Var.c = i2 - TLObject.FLAG_31;
                Object obj = qv4Var.b;
                i = qv4Var.c;
                if (i != 0) {
                    jmf.b(obj);
                    fq9 fq9Var2 = new fq9();
                    try {
                        jv4 sv4Var = new sv4(jv4Var, fq9Var2);
                        qv4Var.a = fq9Var2;
                        qv4Var.c = 1;
                        Object e = iv4Var.e(sv4Var, qv4Var);
                        t23 t23Var = t23.a;
                        if (e == t23Var) {
                            return t23Var;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fq9Var = fq9Var2;
                        th = (Throwable) fq9Var.a;
                        if (th == null) {
                        }
                        if (th != null) {
                        }
                    }
                } else {
                    if (i != 1) {
                        w5c.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fq9Var = qv4Var.a;
                    try {
                        jmf.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        th = (Throwable) fq9Var.a;
                        if ((th == null && th.equals(th)) || ((h86Var = (h86) qv4Var.getContext().get(nu7.b)) != null && h86Var.isCancelled() && (cancellationException = h86Var.getCancellationException()) != null && cancellationException.equals(th))) {
                            throw th;
                        }
                        if (th != null) {
                            return th;
                        }
                        if (th instanceof CancellationException) {
                            i9f.a(th, th);
                            throw th;
                        }
                        i9f.a(th, th);
                        throw th;
                    }
                }
                return null;
            }
        }
        qv4Var = new qv4(x13Var);
        Object obj2 = qv4Var.b;
        i = qv4Var.c;
        if (i != 0) {
        }
        return null;
    }
}
