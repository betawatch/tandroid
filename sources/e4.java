// default package

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class e4 extends io4 implements Runnable {
    public v96 n;
    public Object r;

    public static e4 o(v96 v96Var, gt4 gt4Var) {
        e4 e4Var = new e4();
        v96Var.getClass();
        e4Var.n = v96Var;
        e4Var.r = gt4Var;
        v96Var.b(e4Var, tp3.a);
        return e4Var;
    }

    @Override // u2
    public final void d() {
        v96 v96Var = this.n;
        boolean z = false;
        if ((v96Var != null) & (this.a instanceof i2)) {
            Object obj = this.a;
            if ((obj instanceof i2) && ((i2) obj).a) {
                z = true;
            }
            v96Var.cancel(z);
        }
        this.n = null;
        this.r = null;
    }

    @Override // u2
    public final String j() {
        String str;
        v96 v96Var = this.n;
        Object obj = this.r;
        String j = super.j();
        if (v96Var != null) {
            str = "inputFuture=[" + v96Var + "], ";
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
        v96 v96Var = this.n;
        Object obj = this.r;
        if (((this.a instanceof i2) | (v96Var == null)) || (obj == null)) {
            return;
        }
        this.n = null;
        if (v96Var.isCancelled()) {
            n(v96Var);
            return;
        }
        try {
            try {
                Object apply = ((gt4) obj).apply(pqe.a(v96Var));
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
