// default package

import java.util.concurrent.Future;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class uph {
    public static Object a(Future future) {
        Object obj;
        wyh.s(future.isDone(), "Future was expected to be done: %s", future);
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

    public static tu5 b(Exception exc) {
        tu5 tu5Var = new tu5();
        tu5Var.m(exc);
        return tu5Var;
    }

    public static uu5 c(Object obj) {
        return obj == null ? uu5.b : new uu5(obj);
    }
}
