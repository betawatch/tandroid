// default package

import java.util.concurrent.Future;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class ete {
    public static Object a(Future future) {
        Object obj;
        boolean z = false;
        if (!future.isDone()) {
            qmb.g(b5f.a("Future was expected to be done: %s", future));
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

    public static cr5 b(RuntimeException runtimeException) {
        cr5 cr5Var = new cr5();
        cr5Var.m(runtimeException);
        return cr5Var;
    }

    public static dr5 c(Object obj) {
        return obj == null ? dr5.b : new dr5(obj);
    }
}
