// default package

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class e4 extends do4 implements Runnable {
    public a96 n;
    public Object r;

    public static e4 o(a96 a96Var, bt4 bt4Var) {
        e4 e4Var = new e4();
        a96Var.getClass();
        e4Var.n = a96Var;
        e4Var.r = bt4Var;
        a96Var.b(e4Var, wo3.a);
        return e4Var;
    }

    @Override // u2
    public final void d() {
        a96 a96Var = this.n;
        boolean z = false;
        if ((a96Var != null) & (this.a instanceof i2)) {
            Object obj = this.a;
            if ((obj instanceof i2) && ((i2) obj).a) {
                z = true;
            }
            a96Var.cancel(z);
        }
        this.n = null;
        this.r = null;
    }

    @Override // u2
    public final String j() {
        String str;
        a96 a96Var = this.n;
        Object obj = this.r;
        String j = super.j();
        if (a96Var != null) {
            str = "inputFuture=[" + a96Var + "], ";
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
        a96 a96Var = this.n;
        Object obj = this.r;
        if (((this.a instanceof i2) | (a96Var == null)) || (obj == null)) {
            return;
        }
        this.n = null;
        if (a96Var.isCancelled()) {
            n(a96Var);
            return;
        }
        try {
            try {
                Object apply = ((bt4) obj).apply(cqe.a(a96Var));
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
