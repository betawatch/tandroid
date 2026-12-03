// default package

import java.util.concurrent.Future;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class due {
    public static Object a(Future future) {
        Object obj;
        boolean z = false;
        if (!future.isDone()) {
            knb.g(a6f.a("Future was expected to be done: %s", future));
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

    public static xr5 b(RuntimeException runtimeException) {
        xr5 xr5Var = new xr5();
        xr5Var.m(runtimeException);
        return xr5Var;
    }

    public static yr5 c(Object obj) {
        return obj == null ? yr5.b : new yr5(obj);
    }
}
