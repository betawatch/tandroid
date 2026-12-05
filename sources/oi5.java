// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class oi5 extends mz2 implements vf3 {
    public final Handler c;
    public final boolean d;
    public final oi5 e;

    public oi5(Handler handler, boolean z) {
        this.c = handler;
        this.d = z;
        this.e = z ? this : new oi5(handler, true);
    }

    @Override // vf3
    public final gr3 a(long j, a0c a0cVar, jz2 jz2Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(a0cVar, j)) {
            return new ni5(this, a0cVar, (byte) 0);
        }
        f(jz2Var, a0cVar);
        return zs7.a;
    }

    @Override // vf3
    public final void b(long j, wb1 wb1Var) {
        syd sydVar = new syd(wb1Var, this, (byte) 5);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(sydVar, j)) {
            wb1Var.u(new l43(this, sydVar, (byte) 3));
        } else {
            f(wb1Var.e, sydVar);
        }
    }

    @Override // mz2
    public final void c(jz2 jz2Var, Runnable runnable) {
        if (this.c.post(runnable)) {
            return;
        }
        f(jz2Var, runnable);
    }

    @Override // mz2
    public final boolean d(jz2 jz2Var) {
        return (this.d && yv5.a(Looper.myLooper(), this.c.getLooper())) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof oi5)) {
            return false;
        }
        oi5 oi5Var = (oi5) obj;
        return oi5Var.c == this.c && oi5Var.d == this.d;
    }

    public final void f(jz2 jz2Var, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        mz5 mz5Var = (mz5) jz2Var.get(tj5.c);
        if (mz5Var != null) {
            mz5Var.cancel(cancellationException);
        }
        pe3 pe3Var = dr3.a;
        pd3.c.c(jz2Var, runnable);
    }

    public final int hashCode() {
        return System.identityHashCode(this.c) ^ (this.d ? 1231 : 1237);
    }

    @Override // mz2
    public final String toString() {
        oi5 oi5Var;
        String str;
        pe3 pe3Var = dr3.a;
        oi5 oi5Var2 = kn6.a;
        if (this == oi5Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                oi5Var = oi5Var2.e;
            } catch (UnsupportedOperationException unused) {
                oi5Var = null;
            }
            str = this == oi5Var ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String handler = this.c.toString();
        return this.d ? tg4.p(handler, ".immediate") : handler;
    }
}
