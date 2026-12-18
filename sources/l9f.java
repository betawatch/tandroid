// default package

import java.util.concurrent.Future;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class l9f {
    public static Object a(Future future) {
        Object obj;
        nif.s(future.isDone(), "Future was expected to be done: %s", future);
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

    public static iz5 b(Exception exc) {
        iz5 iz5Var = new iz5();
        iz5Var.m(exc);
        return iz5Var;
    }

    public static jz5 c(Object obj) {
        return obj == null ? jz5.b : new jz5(obj);
    }
}
