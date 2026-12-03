// default package

import java.util.concurrent.Future;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class due {
    public static Object a(Future future) {
        Object obj;
        boolean z = false;
        if (!future.isDone()) {
            jnb.g(a6f.a("Future was expected to be done: %s", future));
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

    public static vr5 b(RuntimeException runtimeException) {
        vr5 vr5Var = new vr5();
        vr5Var.m(runtimeException);
        return vr5Var;
    }

    public static wr5 c(Object obj) {
        return obj == null ? wr5.b : new wr5(obj);
    }
}
