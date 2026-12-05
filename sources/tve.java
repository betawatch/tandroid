// default package

import java.util.concurrent.Future;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class tve {
    public static Object a(Future future) {
        Object obj;
        boolean z = false;
        if (!future.isDone()) {
            xob.c(t7f.a("Future was expected to be done: %s", future));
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

    public static es5 b(RuntimeException runtimeException) {
        es5 es5Var = new es5();
        es5Var.m(runtimeException);
        return es5Var;
    }

    public static fs5 c(Object obj) {
        return obj == null ? fs5.b : new fs5(obj);
    }
}
