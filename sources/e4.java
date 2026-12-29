// default package

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class e4 extends xr4 implements Runnable {
    public we6 n;
    public Object r;

    public static e4 o(we6 we6Var, hx4 hx4Var) {
        e4 e4Var = new e4();
        we6Var.getClass();
        e4Var.n = we6Var;
        e4Var.r = hx4Var;
        we6Var.b(e4Var, cs3.a);
        return e4Var;
    }

    @Override // t2
    public final void d() {
        we6 we6Var = this.n;
        boolean z = false;
        if ((we6Var != null) & (this.a instanceof h2)) {
            Object obj = this.a;
            if ((obj instanceof h2) && ((h2) obj).a) {
                z = true;
            }
            we6Var.cancel(z);
        }
        this.n = null;
        this.r = null;
    }

    @Override // t2
    public final String j() {
        String str;
        we6 we6Var = this.n;
        Object obj = this.r;
        String j = super.j();
        if (we6Var != null) {
            str = "inputFuture=[" + we6Var + "], ";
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
        we6 we6Var = this.n;
        Object obj = this.r;
        if (((this.a instanceof h2) | (we6Var == null)) || (obj == null)) {
            return;
        }
        this.n = null;
        if (we6Var.isCancelled()) {
            n(we6Var);
            return;
        }
        try {
            try {
                Object apply = ((hx4) obj).apply(uph.a(we6Var));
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
