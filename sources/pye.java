// default package

import java.util.concurrent.Future;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class pye {
    public static Object a(Future future) {
        Object obj;
        boolean z = false;
        if (!future.isDone()) {
            trb.b(saf.a("Future was expected to be done: %s", future));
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

    public static mu5 b(RuntimeException runtimeException) {
        mu5 mu5Var = new mu5();
        mu5Var.m(runtimeException);
        return mu5Var;
    }

    public static nu5 c(Object obj) {
        return obj == null ? nu5.b : new nu5(obj);
    }
}
