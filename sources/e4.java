// default package

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class e4 extends ar4 implements Runnable {
    public le6 n;
    public Object r;

    public static e4 o(le6 le6Var, aw4 aw4Var) {
        e4 e4Var = new e4();
        le6Var.getClass();
        e4Var.n = le6Var;
        e4Var.r = aw4Var;
        le6Var.b(e4Var, jr3.a);
        return e4Var;
    }

    @Override // u2
    public final void d() {
        le6 le6Var = this.n;
        boolean z = false;
        if ((le6Var != null) & (this.a instanceof i2)) {
            Object obj = this.a;
            if ((obj instanceof i2) && ((i2) obj).a) {
                z = true;
            }
            le6Var.cancel(z);
        }
        this.n = null;
        this.r = null;
    }

    @Override // u2
    public final String j() {
        String str;
        le6 le6Var = this.n;
        Object obj = this.r;
        String j = super.j();
        if (le6Var != null) {
            str = "inputFuture=[" + le6Var + "], ";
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
        le6 le6Var = this.n;
        Object obj = this.r;
        if (((this.a instanceof i2) | (le6Var == null)) || (obj == null)) {
            return;
        }
        this.n = null;
        if (le6Var.isCancelled()) {
            n(le6Var);
            return;
        }
        try {
            try {
                Object apply = ((aw4) obj).apply(dye.a(le6Var));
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
