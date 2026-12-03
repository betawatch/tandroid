// default package

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class e4 extends zp4 implements Runnable {
    public wb6 n;
    public Object r;

    public static e4 o(wb6 wb6Var, xu4 xu4Var) {
        e4 e4Var = new e4();
        wb6Var.getClass();
        e4Var.n = wb6Var;
        e4Var.r = xu4Var;
        wb6Var.b(e4Var, oq3.a);
        return e4Var;
    }

    @Override // u2
    public final void d() {
        wb6 wb6Var = this.n;
        boolean z = false;
        if ((wb6Var != null) & (this.a instanceof i2)) {
            Object obj = this.a;
            if ((obj instanceof i2) && ((i2) obj).a) {
                z = true;
            }
            wb6Var.cancel(z);
        }
        this.n = null;
        this.r = null;
    }

    @Override // u2
    public final String j() {
        String str;
        wb6 wb6Var = this.n;
        Object obj = this.r;
        String j = super.j();
        if (wb6Var != null) {
            str = "inputFuture=[" + wb6Var + "], ";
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
        wb6 wb6Var = this.n;
        Object obj = this.r;
        if (((this.a instanceof i2) | (wb6Var == null)) || (obj == null)) {
            return;
        }
        this.n = null;
        if (wb6Var.isCancelled()) {
            n(wb6Var);
            return;
        }
        try {
            try {
                Object apply = ((xu4) obj).apply(due.a(wb6Var));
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
