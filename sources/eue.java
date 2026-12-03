// default package

import java.util.concurrent.Future;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class eue {
    public static Object a(Future future) {
        Object obj;
        boolean z = false;
        if (!future.isDone()) {
            knb.g(b6f.a("Future was expected to be done: %s", future));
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

    public static wr5 b(RuntimeException runtimeException) {
        wr5 wr5Var = new wr5();
        wr5Var.m(runtimeException);
        return wr5Var;
    }

    public static xr5 c(Object obj) {
        return obj == null ? xr5.b : new xr5(obj);
    }
}
