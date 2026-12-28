// default package

import java.util.concurrent.Future;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class bmh {
    public static Object a(Future future) {
        Object obj;
        evh.s(future.isDone(), "Future was expected to be done: %s", future);
        boolean z = false;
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

    public static ru5 b(Exception exc) {
        ru5 ru5Var = new ru5();
        ru5Var.m(exc);
        return ru5Var;
    }

    public static su5 c(Object obj) {
        return obj == null ? su5.b : new su5(obj);
    }
}
