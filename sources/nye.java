// default package

import java.util.concurrent.Future;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class nye {
    public static Object a(Future future) {
        Object obj;
        boolean z = false;
        if (!future.isDone()) {
            prb.b(qaf.a("Future was expected to be done: %s", future));
            return null;
        }
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static lu5 b(RuntimeException runtimeException) {
        lu5 lu5Var = new lu5();
        lu5Var.m(runtimeException);
        return lu5Var;
    }

    public static mu5 c(Object obj) {
        return obj == null ? mu5.b : new mu5(obj);
    }
}
