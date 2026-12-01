// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class kh5 extends ty2 implements cf3 {
    public final Handler c;
    public final boolean d;
    public final kh5 e;

    public kh5(Handler handler, boolean z) {
        this.c = handler;
        this.d = z;
        this.e = z ? this : new kh5(handler, true);
    }

    @Override // cf3
    public final kq3 a(long j, sxb sxbVar, qy2 qy2Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(sxbVar, j)) {
            return new jh5(this, sxbVar, (byte) 0);
        }
        f(qy2Var, sxbVar);
        return wq7.a;
    }

    @Override // cf3
    public final void b(long j, jb1 jb1Var) {
        ewd ewdVar = new ewd(jb1Var, this, (byte) 5);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(ewdVar, j)) {
            jb1Var.u(new r33(this, ewdVar, (byte) 3));
        } else {
            f(jb1Var.e, ewdVar);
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
        return (this.d && uu5.a(Looper.myLooper(), this.c.getLooper())) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof kh5)) {
            return false;
        }
        kh5 kh5Var = (kh5) obj;
        return kh5Var.c == this.c && kh5Var.d == this.d;
    }

    public final void f(qy2 qy2Var, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        gy5 gy5Var = (gy5) qy2Var.get(pi5.c);
        if (gy5Var != null) {
            gy5Var.cancel(cancellationException);
        }
        wd3 wd3Var = hq3.a;
        wc3.c.c(qy2Var, runnable);
    }

    public final int hashCode() {
        return System.identityHashCode(this.c) ^ (this.d ? 1231 : 1237);
    }

    @Override // ty2
    public final String toString() {
        kh5 kh5Var;
        String str;
        wd3 wd3Var = hq3.a;
        kh5 kh5Var2 = fm6.a;
        if (this == kh5Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                kh5Var = kh5Var2.e;
            } catch (UnsupportedOperationException unused) {
                kh5Var = null;
            }
            str = this == kh5Var ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String handler = this.c.toString();
        return this.d ? nf4.p(handler, ".immediate") : handler;
    }
}
