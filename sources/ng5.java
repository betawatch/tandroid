// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ng5 extends ay2 implements he3 {
    public final Handler c;
    public final boolean d;
    public final ng5 e;

    public ng5(Handler handler, boolean z) {
        this.c = handler;
        this.d = z;
        this.e = z ? this : new ng5(handler, true);
    }

    @Override // he3
    public final rp3 a(long j, kwb kwbVar, xx2 xx2Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(kwbVar, j)) {
            return new mg5(this, kwbVar, (byte) 0);
        }
        f(xx2Var, kwbVar);
        return tp7.a;
    }

    @Override // he3
    public final void b(long j, xa1 xa1Var) {
        avd avdVar = new avd(xa1Var, this, (byte) 5);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(avdVar, j)) {
            xa1Var.u(new x23(this, avdVar, (byte) 3));
        } else {
            f(xa1Var.e, avdVar);
        }
    }

    @Override // ay2
    public final void c(xx2 xx2Var, Runnable runnable) {
        if (this.c.post(runnable)) {
            return;
        }
        f(xx2Var, runnable);
    }

    @Override // ay2
    public final boolean d(xx2 xx2Var) {
        return (this.d && xt5.a(Looper.myLooper(), this.c.getLooper())) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ng5)) {
            return false;
        }
        ng5 ng5Var = (ng5) obj;
        return ng5Var.c == this.c && ng5Var.d == this.d;
    }

    public final void f(xx2 xx2Var, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        ix5 ix5Var = (ix5) xx2Var.get(sh5.c);
        if (ix5Var != null) {
            ix5Var.cancel(cancellationException);
        }
        cd3 cd3Var = op3.a;
        cc3.c.c(xx2Var, runnable);
    }

    public final int hashCode() {
        return System.identityHashCode(this.c) ^ (this.d ? 1231 : 1237);
    }

    @Override // ay2
    public final String toString() {
        ng5 ng5Var;
        String str;
        cd3 cd3Var = op3.a;
        ng5 ng5Var2 = il6.a;
        if (this == ng5Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                ng5Var = ng5Var2.e;
            } catch (UnsupportedOperationException unused) {
                ng5Var = null;
            }
            str = this == ng5Var ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String handler = this.c.toString();
        return this.d ? se4.p(handler, ".immediate") : handler;
    }
}
