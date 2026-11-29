// default package

import java.util.concurrent.Future;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class pqe {
    public static Object a(Future future) {
        Object obj;
        boolean z = false;
        if (!future.isDone()) {
            okb.g(p2f.a("Future was expected to be done: %s", future));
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

    public static xp5 b(RuntimeException runtimeException) {
        xp5 xp5Var = new xp5();
        xp5Var.m(runtimeException);
        return xp5Var;
    }

    public static yp5 c(Object obj) {
        return obj == null ? yp5.b : new yp5(obj);
    }
}
