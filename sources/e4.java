// default package

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class e4 extends cr4 implements Runnable {
    public cf6 n;
    public Object r;

    public static e4 o(cf6 cf6Var, kw4 kw4Var) {
        e4 e4Var = new e4();
        cf6Var.getClass();
        e4Var.n = cf6Var;
        e4Var.r = kw4Var;
        cf6Var.b(e4Var, pr3.a);
        return e4Var;
    }

    @Override // u2
    public final void d() {
        cf6 cf6Var = this.n;
        boolean z = false;
        if ((cf6Var != null) & (this.a instanceof i2)) {
            Object obj = this.a;
            if ((obj instanceof i2) && ((i2) obj).a) {
                z = true;
            }
            cf6Var.cancel(z);
        }
        this.n = null;
        this.r = null;
    }

    @Override // u2
    public final String j() {
        String str;
        cf6 cf6Var = this.n;
        Object obj = this.r;
        String j = super.j();
        if (cf6Var != null) {
            str = "inputFuture=[" + cf6Var + "], ";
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
        cf6 cf6Var = this.n;
        Object obj = this.r;
        if (((this.a instanceof i2) | (cf6Var == null)) || (obj == null)) {
            return;
        }
        this.n = null;
        if (cf6Var.isCancelled()) {
            n(cf6Var);
            return;
        }
        try {
            try {
                Object apply = ((kw4) obj).apply(v1f.a(cf6Var));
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
