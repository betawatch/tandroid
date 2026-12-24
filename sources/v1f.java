// default package

import java.util.concurrent.Future;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class v1f {
    public static Object a(Future future) {
        Object obj;
        boolean z = false;
        if (!future.isDone()) {
            cub.b(zdf.a("Future was expected to be done: %s", future));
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

    public static yu5 b(RuntimeException runtimeException) {
        yu5 yu5Var = new yu5();
        yu5Var.m(runtimeException);
        return yu5Var;
    }

    public static zu5 c(Object obj) {
        return obj == null ? zu5.b : new zu5(obj);
    }
}
