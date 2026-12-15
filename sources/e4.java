// default package

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class e4 extends cr4 implements Runnable {
    public ne6 n;
    public Object r;

    public static e4 o(ne6 ne6Var, cw4 cw4Var) {
        e4 e4Var = new e4();
        ne6Var.getClass();
        e4Var.n = ne6Var;
        e4Var.r = cw4Var;
        ne6Var.b(e4Var, lr3.a);
        return e4Var;
    }

    @Override // u2
    public final void d() {
        ne6 ne6Var = this.n;
        boolean z = false;
        if ((ne6Var != null) & (this.a instanceof i2)) {
            Object obj = this.a;
            if ((obj instanceof i2) && ((i2) obj).a) {
                z = true;
            }
            ne6Var.cancel(z);
        }
        this.n = null;
        this.r = null;
    }

    @Override // u2
    public final String j() {
        String str;
        ne6 ne6Var = this.n;
        Object obj = this.r;
        String j = super.j();
        if (ne6Var != null) {
            str = "inputFuture=[" + ne6Var + "], ";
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
        ne6 ne6Var = this.n;
        Object obj = this.r;
        if (((this.a instanceof i2) | (ne6Var == null)) || (obj == null)) {
            return;
        }
        this.n = null;
        if (ne6Var.isCancelled()) {
            n(ne6Var);
            return;
        }
        try {
            try {
                Object apply = ((cw4) obj).apply(nye.a(ne6Var));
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
