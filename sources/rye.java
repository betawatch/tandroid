// default package

import java.util.concurrent.Future;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class rye {
    public static Object a(Future future) {
        Object obj;
        boolean z = false;
        if (!future.isDone()) {
            vrb.b(uaf.a("Future was expected to be done: %s", future));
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

    public static ou5 b(RuntimeException runtimeException) {
        ou5 ou5Var = new ou5();
        ou5Var.m(runtimeException);
        return ou5Var;
    }

    public static pu5 c(Object obj) {
        return obj == null ? pu5.b : new pu5(obj);
    }
}
