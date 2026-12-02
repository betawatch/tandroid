// default package

import java.util.concurrent.Future;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
