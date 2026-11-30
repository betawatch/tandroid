// default package

import java.util.concurrent.Future;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class cqe {
    public static Object a(Future future) {
        Object obj;
        boolean z = false;
        if (!future.isDone()) {
            wtb.i(d2f.a("Future was expected to be done: %s", future));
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

    public static bp5 b(RuntimeException runtimeException) {
        bp5 bp5Var = new bp5();
        bp5Var.m(runtimeException);
        return bp5Var;
    }

    public static cp5 c(Object obj) {
        return obj == null ? cp5.b : new cp5(obj);
    }
}
