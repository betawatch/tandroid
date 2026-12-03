// default package

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class e4 extends xp4 implements Runnable {
    public ub6 n;
    public Object r;

    public static e4 o(ub6 ub6Var, vu4 vu4Var) {
        e4 e4Var = new e4();
        ub6Var.getClass();
        e4Var.n = ub6Var;
        e4Var.r = vu4Var;
        ub6Var.b(e4Var, nq3.a);
        return e4Var;
    }

    @Override // u2
    public final void d() {
        ub6 ub6Var = this.n;
        boolean z = false;
        if ((ub6Var != null) & (this.a instanceof i2)) {
            Object obj = this.a;
            if ((obj instanceof i2) && ((i2) obj).a) {
                z = true;
            }
            ub6Var.cancel(z);
        }
        this.n = null;
        this.r = null;
    }

    @Override // u2
    public final String j() {
        String str;
        ub6 ub6Var = this.n;
        Object obj = this.r;
        String j = super.j();
        if (ub6Var != null) {
            str = "inputFuture=[" + ub6Var + "], ";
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
        ub6 ub6Var = this.n;
        Object obj = this.r;
        if (((this.a instanceof i2) | (ub6Var == null)) || (obj == null)) {
            return;
        }
        this.n = null;
        if (ub6Var.isCancelled()) {
            n(ub6Var);
            return;
        }
        try {
            try {
                Object apply = ((vu4) obj).apply(due.a(ub6Var));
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
