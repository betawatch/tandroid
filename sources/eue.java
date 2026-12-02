// default package

import java.util.concurrent.Future;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
