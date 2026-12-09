// default package

import java.util.concurrent.Future;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class rwe {
    public static Object a(Future future) {
        Object obj;
        boolean z = false;
        if (!future.isDone()) {
            bqb.d(t8f.a("Future was expected to be done: %s", future));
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

    public static pt5 b(RuntimeException runtimeException) {
        pt5 pt5Var = new pt5();
        pt5Var.m(runtimeException);
        return pt5Var;
    }

    public static qt5 c(Object obj) {
        return obj == null ? qt5.b : new qt5(obj);
    }
}
