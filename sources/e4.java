// default package

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class e4 extends uv4 implements Runnable {
    public xk6 n;
    public Object r;

    public static e4 o(xk6 xk6Var, g15 g15Var) {
        e4 e4Var = new e4();
        xk6Var.getClass();
        e4Var.n = xk6Var;
        e4Var.r = g15Var;
        xk6Var.b(e4Var, cv3.a);
        return e4Var;
    }

    @Override // t2
    public final void d() {
        xk6 xk6Var = this.n;
        boolean z = false;
        if ((xk6Var != null) & (this.a instanceof h2)) {
            Object obj = this.a;
            if ((obj instanceof h2) && ((h2) obj).a) {
                z = true;
            }
            xk6Var.cancel(z);
        }
        this.n = null;
        this.r = null;
    }

    @Override // t2
    public final String j() {
        String str;
        xk6 xk6Var = this.n;
        Object obj = this.r;
        String j = super.j();
        if (xk6Var != null) {
            str = "inputFuture=[" + xk6Var + "], ";
        } else {
            str = "";
        }
        if (obj == null) {
            if (j != null) {
                return str.concat(j);
            }
            return null;
        }
        return str + "function=[" + obj + "]";
    }

    @Override // java.lang.Runnable
    public final void run() {
        xk6 xk6Var = this.n;
        Object obj = this.r;
        if (((this.a instanceof h2) | (xk6Var == null)) || (obj == null)) {
            return;
        }
        this.n = null;
        if (xk6Var.isCancelled()) {
            n(xk6Var);
            return;
        }
        try {
            try {
                Object apply = ((g15) obj).apply(kvg.a(xk6Var));
                this.r = null;
                l(apply);
            } catch (Throwable th) {
                try {
                    if (th instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                    }
                    m(th);
                } finally {
                    this.r = null;
                }
            }
        } catch (Error e) {
            m(e);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (ExecutionException e2) {
            m(e2.getCause());
        } catch (Exception e3) {
            m(e3);
        }
    }
}
