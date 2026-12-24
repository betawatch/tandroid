// default package

import java.util.concurrent.Future;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class v1f {
    public static Object a(Future future) {
        Object obj;
        boolean z = false;
        if (!future.isDone()) {
            cub.b(ydf.a("Future was expected to be done: %s", future));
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
