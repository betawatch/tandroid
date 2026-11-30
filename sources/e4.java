// default package

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class e4 extends io4 implements Runnable {
    public da6 n;
    public Object r;

    public static e4 o(da6 da6Var, gt4 gt4Var) {
        e4 e4Var = new e4();
        da6Var.getClass();
        e4Var.n = da6Var;
        e4Var.r = gt4Var;
        da6Var.b(e4Var, zo3.a);
        return e4Var;
    }

    @Override // u2
    public final void d() {
        da6 da6Var = this.n;
        boolean z = false;
        if ((da6Var != null) & (this.a instanceof i2)) {
            Object obj = this.a;
            if ((obj instanceof i2) && ((i2) obj).a) {
                z = true;
            }
            da6Var.cancel(z);
        }
        this.n = null;
        this.r = null;
    }

    @Override // u2
    public final String j() {
        String str;
        da6 da6Var = this.n;
        Object obj = this.r;
        String j = super.j();
        if (da6Var != null) {
            str = "inputFuture=[" + da6Var + "], ";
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
        da6 da6Var = this.n;
        Object obj = this.r;
        if (((this.a instanceof i2) | (da6Var == null)) || (obj == null)) {
            return;
        }
        this.n = null;
        if (da6Var.isCancelled()) {
            n(da6Var);
            return;
        }
        try {
            try {
                Object apply = ((gt4) obj).apply(zre.a(da6Var));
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
