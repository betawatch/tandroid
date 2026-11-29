// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class eg5 extends vy2 implements ff3 {
    public final Handler c;
    public final boolean d;
    public final eg5 e;

    public eg5(Handler handler, boolean z) {
        this.c = handler;
        this.d = z;
        this.e = z ? this : new eg5(handler, true);
    }

    @Override // ff3
    public final lq3 a(long j, pvb pvbVar, sy2 sy2Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(pvbVar, j)) {
            return new dg5(this, pvbVar, (byte) 0);
        }
        f(sy2Var, pvbVar);
        return wo7.a;
    }

    @Override // ff3
    public final void b(long j, xb1 xb1Var) {
        ttd ttdVar = new ttd(xb1Var, this, (byte) 5);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(ttdVar, j)) {
            xb1Var.u(new t33(this, ttdVar, (byte) 3));
        } else {
            f(xb1Var.e, ttdVar);
        }
    }

    @Override // vy2
    public final void c(sy2 sy2Var, Runnable runnable) {
        if (this.c.post(runnable)) {
            return;
        }
        f(sy2Var, runnable);
    }

    @Override // vy2
    public final boolean d(sy2 sy2Var) {
        return (this.d && pt5.a(Looper.myLooper(), this.c.getLooper())) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof eg5)) {
            return false;
        }
        eg5 eg5Var = (eg5) obj;
        return eg5Var.c == this.c && eg5Var.d == this.d;
    }

    public final void f(sy2 sy2Var, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        ax5 ax5Var = (ax5) sy2Var.get(jh5.c);
        if (ax5Var != null) {
            ax5Var.cancel(cancellationException);
        }
        yd3 yd3Var = iq3.a;
        yc3.c.c(sy2Var, runnable);
    }

    public final int hashCode() {
        return System.identityHashCode(this.c) ^ (this.d ? 1231 : 1237);
    }

    @Override // vy2
    public final String toString() {
        eg5 eg5Var;
        String str;
        yd3 yd3Var = iq3.a;
        eg5 eg5Var2 = zk6.a;
        if (this == eg5Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                eg5Var = eg5Var2.e;
            } catch (UnsupportedOperationException unused) {
                eg5Var = null;
            }
            str = this == eg5Var ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String handler = this.c.toString();
        return this.d ? te4.o(handler, ".immediate") : handler;
    }
}
