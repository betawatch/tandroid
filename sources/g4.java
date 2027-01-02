// default package

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class g4 extends rn4 implements Runnable {
    public f96 n;
    public Object r;

    public static g4 p(f96 f96Var, xs4 xs4Var) {
        g4 g4Var = new g4();
        f96Var.getClass();
        g4Var.n = f96Var;
        g4Var.r = xs4Var;
        f96Var.b(g4Var, dp3.a);
        return g4Var;
    }

    @Override // o2
    public final void f() {
        f96 f96Var = this.n;
        boolean z = false;
        if ((f96Var != null) & (this.a instanceof h2)) {
            Object obj = this.a;
            if ((obj instanceof h2) && ((h2) obj).a) {
                z = true;
            }
            f96Var.cancel(z);
        }
        this.n = null;
        this.r = null;
    }

    @Override // o2
    public final String l() {
        String str;
        f96 f96Var = this.n;
        Object obj = this.r;
        String l = super.l();
        if (f96Var != null) {
            str = "inputFuture=[" + f96Var + "], ";
        } else {
            str = "";
        }
        if (obj == null) {
            if (l != null) {
                return str.concat(l);
            }
            return null;
        }
        return str + "function=[" + obj + "]";
    }

    @Override // java.lang.Runnable
    public final void run() {
        f96 f96Var = this.n;
        Object obj = this.r;
        if (((this.a instanceof h2) | (f96Var == null)) || (obj == null)) {
            return;
        }
        this.n = null;
        if (f96Var.isCancelled()) {
            o(f96Var);
            return;
        }
        try {
            try {
                Object apply = ((xs4) obj).apply(fyh.a(f96Var));
                this.r = null;
                m(apply);
            } catch (Throwable th) {
                try {
                    if (th instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                    }
                    n(th);
                } finally {
                    this.r = null;
                }
            }
        } catch (Error e) {
            n(e);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (ExecutionException e2) {
            n(e2.getCause());
        } catch (Exception e3) {
            n(e3);
        }
    }
}
