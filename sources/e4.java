// default package

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class e4 extends dr4 implements Runnable {
    public oe6 n;
    public Object r;

    public static e4 o(oe6 oe6Var, dw4 dw4Var) {
        e4 e4Var = new e4();
        oe6Var.getClass();
        e4Var.n = oe6Var;
        e4Var.r = dw4Var;
        oe6Var.b(e4Var, mr3.a);
        return e4Var;
    }

    @Override // u2
    public final void d() {
        oe6 oe6Var = this.n;
        boolean z = false;
        if ((oe6Var != null) & (this.a instanceof i2)) {
            Object obj = this.a;
            if ((obj instanceof i2) && ((i2) obj).a) {
                z = true;
            }
            oe6Var.cancel(z);
        }
        this.n = null;
        this.r = null;
    }

    @Override // u2
    public final String j() {
        String str;
        oe6 oe6Var = this.n;
        Object obj = this.r;
        String j = super.j();
        if (oe6Var != null) {
            str = "inputFuture=[" + oe6Var + "], ";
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
        oe6 oe6Var = this.n;
        Object obj = this.r;
        if (((this.a instanceof i2) | (oe6Var == null)) || (obj == null)) {
            return;
        }
        this.n = null;
        if (oe6Var.isCancelled()) {
            n(oe6Var);
            return;
        }
        try {
            try {
                Object apply = ((dw4) obj).apply(pye.a(oe6Var));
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
