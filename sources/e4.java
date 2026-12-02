// default package

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class e4 extends ep4 implements Runnable {
    public bb6 n;
    public Object r;

    public static e4 o(bb6 bb6Var, cu4 cu4Var) {
        e4 e4Var = new e4();
        bb6Var.getClass();
        e4Var.n = bb6Var;
        e4Var.r = cu4Var;
        bb6Var.b(e4Var, sp3.a);
        return e4Var;
    }

    @Override // u2
    public final void d() {
        bb6 bb6Var = this.n;
        boolean z = false;
        if ((bb6Var != null) & (this.a instanceof i2)) {
            Object obj = this.a;
            if ((obj instanceof i2) && ((i2) obj).a) {
                z = true;
            }
            bb6Var.cancel(z);
        }
        this.n = null;
        this.r = null;
    }

    @Override // u2
    public final String j() {
        String str;
        bb6 bb6Var = this.n;
        Object obj = this.r;
        String j = super.j();
        if (bb6Var != null) {
            str = "inputFuture=[" + bb6Var + "], ";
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
        bb6 bb6Var = this.n;
        Object obj = this.r;
        if (((this.a instanceof i2) | (bb6Var == null)) || (obj == null)) {
            return;
        }
        this.n = null;
        if (bb6Var.isCancelled()) {
            n(bb6Var);
            return;
        }
        try {
            try {
                Object apply = ((cu4) obj).apply(fte.a(bb6Var));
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
