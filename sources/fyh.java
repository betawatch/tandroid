// default package

import java.util.concurrent.Future;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class fyh {
    public static Object a(Future future) {
        Object obj;
        d7i.s(future.isDone(), "Future was expected to be done: %s", future);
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

    public static mp5 b(Exception exc) {
        mp5 mp5Var = new mp5();
        mp5Var.n(exc);
        return mp5Var;
    }

    public static np5 c(Object obj) {
        return obj == null ? np5.b : new np5(obj);
    }
}
