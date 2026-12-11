// default package

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class e4 extends nq4 implements Runnable {
    public pd6 n;
    public Object r;

    public static e4 o(pd6 pd6Var, nv4 nv4Var) {
        e4 e4Var = new e4();
        pd6Var.getClass();
        e4Var.n = pd6Var;
        e4Var.r = nv4Var;
        pd6Var.b(e4Var, vq3.a);
        return e4Var;
    }

    @Override // u2
    public final void d() {
        pd6 pd6Var = this.n;
        boolean z = false;
        if ((pd6Var != null) & (this.a instanceof i2)) {
            Object obj = this.a;
            if ((obj instanceof i2) && ((i2) obj).a) {
                z = true;
            }
            pd6Var.cancel(z);
        }
        this.n = null;
        this.r = null;
    }

    @Override // u2
    public final String j() {
        String str;
        pd6 pd6Var = this.n;
        Object obj = this.r;
        String j = super.j();
        if (pd6Var != null) {
            str = "inputFuture=[" + pd6Var + "], ";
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
        pd6 pd6Var = this.n;
        Object obj = this.r;
        if (((this.a instanceof i2) | (pd6Var == null)) || (obj == null)) {
            return;
        }
        this.n = null;
        if (pd6Var.isCancelled()) {
            n(pd6Var);
            return;
        }
        try {
            try {
                Object apply = ((nv4) obj).apply(jwe.a(pd6Var));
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
