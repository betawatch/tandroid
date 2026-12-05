// default package

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class e4 extends hq4 implements Runnable {
    public gc6 n;
    public Object r;

    public static e4 o(gc6 gc6Var, fv4 fv4Var) {
        e4 e4Var = new e4();
        gc6Var.getClass();
        e4Var.n = gc6Var;
        e4Var.r = fv4Var;
        gc6Var.b(e4Var, oq3.a);
        return e4Var;
    }

    @Override // u2
    public final void d() {
        gc6 gc6Var = this.n;
        boolean z = false;
        if ((gc6Var != null) & (this.a instanceof i2)) {
            Object obj = this.a;
            if ((obj instanceof i2) && ((i2) obj).a) {
                z = true;
            }
            gc6Var.cancel(z);
        }
        this.n = null;
        this.r = null;
    }

    @Override // u2
    public final String j() {
        String str;
        gc6 gc6Var = this.n;
        Object obj = this.r;
        String j = super.j();
        if (gc6Var != null) {
            str = "inputFuture=[" + gc6Var + "], ";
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
        gc6 gc6Var = this.n;
        Object obj = this.r;
        if (((this.a instanceof i2) | (gc6Var == null)) || (obj == null)) {
            return;
        }
        this.n = null;
        if (gc6Var.isCancelled()) {
            n(gc6Var);
            return;
        }
        try {
            try {
                Object apply = ((fv4) obj).apply(tve.a(gc6Var));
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
