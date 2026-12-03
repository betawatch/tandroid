// default package

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class e4 extends yp4 implements Runnable {
    public vb6 n;
    public Object r;

    public static e4 o(vb6 vb6Var, wu4 wu4Var) {
        e4 e4Var = new e4();
        vb6Var.getClass();
        e4Var.n = vb6Var;
        e4Var.r = wu4Var;
        vb6Var.b(e4Var, nq3.a);
        return e4Var;
    }

    @Override // u2
    public final void d() {
        vb6 vb6Var = this.n;
        boolean z = false;
        if ((vb6Var != null) & (this.a instanceof i2)) {
            Object obj = this.a;
            if ((obj instanceof i2) && ((i2) obj).a) {
                z = true;
            }
            vb6Var.cancel(z);
        }
        this.n = null;
        this.r = null;
    }

    @Override // u2
    public final String j() {
        String str;
        vb6 vb6Var = this.n;
        Object obj = this.r;
        String j = super.j();
        if (vb6Var != null) {
            str = "inputFuture=[" + vb6Var + "], ";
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
        vb6 vb6Var = this.n;
        Object obj = this.r;
        if (((this.a instanceof i2) | (vb6Var == null)) || (obj == null)) {
            return;
        }
        this.n = null;
        if (vb6Var.isCancelled()) {
            n(vb6Var);
            return;
        }
        try {
            try {
                Object apply = ((wu4) obj).apply(eue.a(vb6Var));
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
