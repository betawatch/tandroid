// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class lh5 extends ty2 implements cf3 {
    public final Handler c;
    public final boolean d;
    public final lh5 e;

    public lh5(Handler handler, boolean z) {
        this.c = handler;
        this.d = z;
        this.e = z ? this : new lh5(handler, true);
    }

    @Override // cf3
    public final lq3 a(long j, qxb qxbVar, qy2 qy2Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(qxbVar, j)) {
            return new kh5(this, qxbVar, (byte) 0);
        }
        f(qy2Var, qxbVar);
        return vq7.a;
    }

    @Override // cf3
    public final void b(long j, jb1 jb1Var) {
        dwd dwdVar = new dwd(jb1Var, this, (byte) 5);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(dwdVar, j)) {
            jb1Var.u(new r33(this, dwdVar, (byte) 3));
        } else {
            f(jb1Var.e, dwdVar);
        }
    }

    @Override // ty2
    public final void c(qy2 qy2Var, Runnable runnable) {
        if (this.c.post(runnable)) {
            return;
        }
        f(qy2Var, runnable);
    }

    @Override // ty2
    public final boolean d(qy2 qy2Var) {
        return (this.d && vu5.a(Looper.myLooper(), this.c.getLooper())) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof lh5)) {
            return false;
        }
        lh5 lh5Var = (lh5) obj;
        return lh5Var.c == this.c && lh5Var.d == this.d;
    }

    public final void f(qy2 qy2Var, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        hy5 hy5Var = (hy5) qy2Var.get(qi5.c);
        if (hy5Var != null) {
            hy5Var.cancel(cancellationException);
        }
        wd3 wd3Var = iq3.a;
        wc3.c.c(qy2Var, runnable);
    }

    public final int hashCode() {
        return System.identityHashCode(this.c) ^ (this.d ? 1231 : 1237);
    }

    @Override // ty2
    public final String toString() {
        lh5 lh5Var;
        String str;
        wd3 wd3Var = iq3.a;
        lh5 lh5Var2 = gm6.a;
        if (this == lh5Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                lh5Var = lh5Var2.e;
            } catch (UnsupportedOperationException unused) {
                lh5Var = null;
            }
            str = this == lh5Var ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String handler = this.c.toString();
        return this.d ? of4.p(handler, ".immediate") : handler;
    }
}
