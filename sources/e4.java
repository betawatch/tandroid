// default package

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class e4 extends wr4 implements Runnable {
    public se6 n;
    public Object r;

    public static e4 o(se6 se6Var, gx4 gx4Var) {
        e4 e4Var = new e4();
        se6Var.getClass();
        e4Var.n = se6Var;
        e4Var.r = gx4Var;
        se6Var.b(e4Var, bs3.a);
        return e4Var;
    }

    @Override // t2
    public final void d() {
        se6 se6Var = this.n;
        boolean z = false;
        if ((se6Var != null) & (this.a instanceof h2)) {
            Object obj = this.a;
            if ((obj instanceof h2) && ((h2) obj).a) {
                z = true;
            }
            se6Var.cancel(z);
        }
        this.n = null;
        this.r = null;
    }

    @Override // t2
    public final String j() {
        String str;
        se6 se6Var = this.n;
        Object obj = this.r;
        String j = super.j();
        if (se6Var != null) {
            str = "inputFuture=[" + se6Var + "], ";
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
        se6 se6Var = this.n;
        Object obj = this.r;
        if (((this.a instanceof h2) | (se6Var == null)) || (obj == null)) {
            return;
        }
        this.n = null;
        if (se6Var.isCancelled()) {
            n(se6Var);
            return;
        }
        try {
            try {
                Object apply = ((gx4) obj).apply(bmh.a(se6Var));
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
