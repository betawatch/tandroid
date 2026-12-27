// default package

import java.io.Serializable;
import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class gtg {
    /* JADX WARN: Removed duplicated region for block: B:30:0x007c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Serializable a(bv4 bv4Var, cv4 cv4Var, o13 o13Var) {
        jv4 jv4Var;
        int i;
        ap9 ap9Var;
        Throwable th;
        x76 x76Var;
        CancellationException cancellationException;
        if (o13Var instanceof jv4) {
            jv4Var = (jv4) o13Var;
            int i2 = jv4Var.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                jv4Var.c = i2 - TLObject.FLAG_31;
                Object obj = jv4Var.b;
                i = jv4Var.c;
                if (i != 0) {
                    c4h.b(obj);
                    ap9 ap9Var2 = new ap9();
                    try {
                        cv4 lv4Var = new lv4(cv4Var, ap9Var2);
                        jv4Var.a = ap9Var2;
                        jv4Var.c = 1;
                        Object f = bv4Var.f(lv4Var, jv4Var);
                        k23 k23Var = k23.a;
                        if (f == k23Var) {
                            return k23Var;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        ap9Var = ap9Var2;
                        th = (Throwable) ap9Var.a;
                        if (th == null) {
                        }
                        if (th != null) {
                        }
                    }
                } else {
                    if (i != 1) {
                        ujd.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ap9Var = jv4Var.a;
                    try {
                        c4h.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        th = (Throwable) ap9Var.a;
                        if ((th == null && th.equals(th)) || ((x76Var = (x76) jv4Var.getContext().get(vt7.b)) != null && x76Var.isCancelled() && (cancellationException = x76Var.getCancellationException()) != null && cancellationException.equals(th))) {
                            throw th;
                        }
                        if (th != null) {
                            return th;
                        }
                        if (th instanceof CancellationException) {
                            hrg.a(th, th);
                            throw th;
                        }
                        hrg.a(th, th);
                        throw th;
                    }
                }
                return null;
            }
        }
        jv4Var = new jv4(o13Var);
        Object obj2 = jv4Var.b;
        i = jv4Var.c;
        if (i != 0) {
        }
        return null;
    }
}
