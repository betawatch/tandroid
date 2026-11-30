// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class jf5 extends yx2 implements ee3 {
    public final Handler c;
    public final boolean d;
    public final jf5 e;

    public jf5(Handler handler, boolean z) {
        this.c = handler;
        this.d = z;
        this.e = z ? this : new jf5(handler, true);
    }

    @Override // ee3
    public final op3 a(long j, dvb dvbVar, vx2 vx2Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(dvbVar, j)) {
            return new if5(this, dvbVar, (byte) 0);
        }
        f(vx2Var, dvbVar);
        return mo7.a;
    }

    @Override // ee3
    public final void b(long j, xa1 xa1Var) {
        ftd ftdVar = new ftd(xa1Var, this, (byte) 5);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(ftdVar, j)) {
            xa1Var.u(new v23(this, ftdVar, (byte) 3));
        } else {
            f(xa1Var.e, ftdVar);
        }
    }

    @Override // yx2
    public final void c(vx2 vx2Var, Runnable runnable) {
        if (this.c.post(runnable)) {
            return;
        }
        f(vx2Var, runnable);
    }

    @Override // yx2
    public final boolean d(vx2 vx2Var) {
        return (this.d && us5.a(Looper.myLooper(), this.c.getLooper())) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof jf5)) {
            return false;
        }
        jf5 jf5Var = (jf5) obj;
        return jf5Var.c == this.c && jf5Var.d == this.d;
    }

    public final void f(vx2 vx2Var, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        fw5 fw5Var = (fw5) vx2Var.get(og5.c);
        if (fw5Var != null) {
            fw5Var.cancel(cancellationException);
        }
        zc3 zc3Var = lp3.a;
        zb3.c.c(vx2Var, runnable);
    }

    public final int hashCode() {
        return System.identityHashCode(this.c) ^ (this.d ? 1231 : 1237);
    }

    @Override // yx2
    public final String toString() {
        jf5 jf5Var;
        String str;
        zc3 zc3Var = lp3.a;
        jf5 jf5Var2 = ek6.a;
        if (this == jf5Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                jf5Var = jf5Var2.e;
            } catch (UnsupportedOperationException unused) {
                jf5Var = null;
            }
            str = this == jf5Var ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String handler = this.c.toString();
        return this.d ? me4.o(handler, ".immediate") : handler;
    }
}
