// default package

import java.util.concurrent.Future;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class jwe {
    public static Object a(Future future) {
        Object obj;
        boolean z = false;
        if (!future.isDone()) {
            xpb.d(k8f.a("Future was expected to be done: %s", future));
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

    public static ot5 b(RuntimeException runtimeException) {
        ot5 ot5Var = new ot5();
        ot5Var.m(runtimeException);
        return ot5Var;
    }

    public static pt5 c(Object obj) {
        return obj == null ? pt5.b : new pt5(obj);
    }
}
