// default package

import java.util.concurrent.Future;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class hyh {
    public static Object a(Future future) {
        Object obj;
        a7i.s(future.isDone(), "Future was expected to be done: %s", future);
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

    public static kr5 b(Exception exc) {
        kr5 kr5Var = new kr5();
        kr5Var.n(exc);
        return kr5Var;
    }

    public static lr5 c(Object obj) {
        return obj == null ? lr5.b : new lr5(obj);
    }
}
