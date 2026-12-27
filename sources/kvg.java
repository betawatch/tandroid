// default package

import java.util.concurrent.Future;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class kvg {
    public static Object a(Future future) {
        Object obj;
        i4h.s(future.isDone(), "Future was expected to be done: %s", future);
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

    public static h06 b(Exception exc) {
        h06 h06Var = new h06();
        h06Var.m(exc);
        return h06Var;
    }

    public static i06 c(Object obj) {
        return obj == null ? i06.b : new i06(obj);
    }
}
