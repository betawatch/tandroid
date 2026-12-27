// default package

import java.io.Serializable;
import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class uug {
    /* JADX WARN: Removed duplicated region for block: B:30:0x007c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Serializable a(cv4 cv4Var, dv4 dv4Var, p13 p13Var) {
        kv4 kv4Var;
        int i;
        zp9 zp9Var;
        Throwable th;
        z76 z76Var;
        CancellationException cancellationException;
        if (p13Var instanceof kv4) {
            kv4Var = (kv4) p13Var;
            int i2 = kv4Var.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                kv4Var.c = i2 - TLObject.FLAG_31;
                Object obj = kv4Var.b;
                i = kv4Var.c;
                if (i != 0) {
                    q5h.b(obj);
                    zp9 zp9Var2 = new zp9();
                    try {
                        dv4 mv4Var = new mv4(dv4Var, zp9Var2);
                        kv4Var.a = zp9Var2;
                        kv4Var.c = 1;
                        Object f = cv4Var.f(mv4Var, kv4Var);
                        l23 l23Var = l23.a;
                        if (f == l23Var) {
                            return l23Var;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        zp9Var = zp9Var2;
                        th = (Throwable) zp9Var.a;
                        if (th == null) {
                        }
                        if (th != null) {
                        }
                    }
                } else {
                    if (i != 1) {
                        dld.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    zp9Var = kv4Var.a;
                    try {
                        q5h.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        th = (Throwable) zp9Var.a;
                        if ((th == null && th.equals(th)) || ((z76Var = (z76) kv4Var.getContext().get(ju7.b)) != null && z76Var.isCancelled() && (cancellationException = z76Var.getCancellationException()) != null && cancellationException.equals(th))) {
                            throw th;
                        }
                        if (th != null) {
                            return th;
                        }
                        if (th instanceof CancellationException) {
                            qsg.a(th, th);
                            throw th;
                        }
                        qsg.a(th, th);
                        throw th;
                    }
                }
                return null;
            }
        }
        kv4Var = new kv4(p13Var);
        Object obj2 = kv4Var.b;
        i = kv4Var.c;
        if (i != 0) {
        }
        return null;
    }
}
