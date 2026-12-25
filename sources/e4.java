// default package

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class e4 extends yv4 implements Runnable {
    public bl6 n;
    public Object r;

    public static e4 o(bl6 bl6Var, k15 k15Var) {
        e4 e4Var = new e4();
        bl6Var.getClass();
        e4Var.n = bl6Var;
        e4Var.r = k15Var;
        bl6Var.b(e4Var, gv3.a);
        return e4Var;
    }

    @Override // t2
    public final void d() {
        bl6 bl6Var = this.n;
        boolean z = false;
        if ((bl6Var != null) & (this.a instanceof h2)) {
            Object obj = this.a;
            if ((obj instanceof h2) && ((h2) obj).a) {
                z = true;
            }
            bl6Var.cancel(z);
        }
        this.n = null;
        this.r = null;
    }

    @Override // t2
    public final String j() {
        String str;
        bl6 bl6Var = this.n;
        Object obj = this.r;
        String j = super.j();
        if (bl6Var != null) {
            str = "inputFuture=[" + bl6Var + "], ";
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
        bl6 bl6Var = this.n;
        Object obj = this.r;
        if (((this.a instanceof h2) | (bl6Var == null)) || (obj == null)) {
            return;
        }
        this.n = null;
        if (bl6Var.isCancelled()) {
            n(bl6Var);
            return;
        }
        try {
            try {
                Object apply = ((k15) obj).apply(vaf.a(bl6Var));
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
