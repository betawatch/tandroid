// default package

import java.util.concurrent.Future;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class fte {
    public static Object a(Future future) {
        Object obj;
        boolean z = false;
        if (!future.isDone()) {
            rmb.g(c5f.a("Future was expected to be done: %s", future));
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

    public static br5 b(RuntimeException runtimeException) {
        br5 br5Var = new br5();
        br5Var.m(runtimeException);
        return br5Var;
    }

    public static cr5 c(Object obj) {
        return obj == null ? cr5.b : new cr5(obj);
    }
}
