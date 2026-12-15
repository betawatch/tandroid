// default package

import java.util.concurrent.Future;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class dye {
    public static Object a(Future future) {
        Object obj;
        boolean z = false;
        if (!future.isDone()) {
            irb.b(gaf.a("Future was expected to be done: %s", future));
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

    public static ju5 b(RuntimeException runtimeException) {
        ju5 ju5Var = new ju5();
        ju5Var.m(runtimeException);
        return ju5Var;
    }

    public static ku5 c(Object obj) {
        return obj == null ? ku5.b : new ku5(obj);
    }
}
