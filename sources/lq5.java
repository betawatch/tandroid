// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class lq5 extends e23 implements ak3 {
    public final Handler c;
    public final boolean d;
    public final lq5 e;

    public lq5(Handler handler, boolean z) {
        this.c = handler;
        this.d = z;
        this.e = z ? this : new lq5(handler, true);
    }

    @Override // ak3
    public final tv3 a(long j, evd evdVar, b23 b23Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(evdVar, j)) {
            return new kq5(this, evdVar, (byte) 0);
        }
        i(b23Var, evdVar);
        return w18.a;
    }

    @Override // ak3
    public final void b(long j, sd1 sd1Var) {
        dwf dwfVar = new dwf((Object) sd1Var, (Object) this, (byte) 5);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(dwfVar, j)) {
            sd1Var.u(new e73(this, dwfVar, (byte) 3));
        } else {
            i(sd1Var.e, dwfVar);
        }
    }

    @Override // e23
    public final void d(b23 b23Var, Runnable runnable) {
        if (this.c.post(runnable)) {
            return;
        }
        i(b23Var, runnable);
    }

    @Override // e23
    public final boolean e(b23 b23Var) {
        return (this.d && g46.a(Looper.myLooper(), this.c.getLooper())) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof lq5)) {
            return false;
        }
        lq5 lq5Var = (lq5) obj;
        return lq5Var.c == this.c && lq5Var.d == this.d;
    }

    public final int hashCode() {
        return System.identityHashCode(this.c) ^ (this.d ? 1231 : 1237);
    }

    public final void i(b23 b23Var, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        x76 x76Var = (x76) b23Var.get(vt7.b);
        if (x76Var != null) {
            x76Var.cancel(cancellationException);
        }
        ci3 ci3Var = qv3.a;
        bh3.c.d(b23Var, runnable);
    }

    @Override // e23
    public final String toString() {
        lq5 lq5Var;
        String str;
        ci3 ci3Var = qv3.a;
        lq5 lq5Var2 = dw6.a;
        if (this == lq5Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                lq5Var = lq5Var2.e;
            } catch (UnsupportedOperationException unused) {
                lq5Var = null;
            }
            str = this == lq5Var ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String handler = this.c.toString();
        return this.d ? jl4.q(handler, ".immediate") : handler;
    }
}
