// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class sq5 extends l23 implements ik3 {
    public final Handler c;
    public final boolean d;
    public final sq5 e;

    public sq5(Handler handler, boolean z) {
        this.c = handler;
        this.d = z;
        this.e = z ? this : new sq5(handler, true);
    }

    @Override // ik3
    public final yv3 a(long j, dcc dccVar, i23 i23Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(dccVar, j)) {
            return new rq5(this, dccVar, (byte) 0);
        }
        i(i23Var, dccVar);
        return c28.a;
    }

    @Override // ik3
    public final void b(long j, xd1 xd1Var) {
        dde ddeVar = new dde((Object) xd1Var, (Object) this, (byte) 5);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(ddeVar, j)) {
            xd1Var.u(new m73(this, ddeVar, (byte) 3));
        } else {
            i(xd1Var.e, ddeVar);
        }
    }

    @Override // l23
    public final void d(i23 i23Var, Runnable runnable) {
        if (this.c.post(runnable)) {
            return;
        }
        i(i23Var, runnable);
    }

    @Override // l23
    public final boolean e(i23 i23Var) {
        return (this.d && n46.a(Looper.myLooper(), this.c.getLooper())) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof sq5)) {
            return false;
        }
        sq5 sq5Var = (sq5) obj;
        return sq5Var.c == this.c && sq5Var.d == this.d;
    }

    public final int hashCode() {
        return System.identityHashCode(this.c) ^ (this.d ? 1231 : 1237);
    }

    public final void i(i23 i23Var, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        e86 e86Var = (e86) i23Var.get(zt7.b);
        if (e86Var != null) {
            e86Var.cancel(cancellationException);
        }
        ki3 ki3Var = vv3.a;
        ih3.c.d(i23Var, runnable);
    }

    @Override // l23
    public final String toString() {
        sq5 sq5Var;
        String str;
        ki3 ki3Var = vv3.a;
        sq5 sq5Var2 = jw6.a;
        if (this == sq5Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                sq5Var = sq5Var2.e;
            } catch (UnsupportedOperationException unused) {
                sq5Var = null;
            }
            str = this == sq5Var ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String handler = this.c.toString();
        return this.d ? pl4.q(handler, ".immediate") : handler;
    }
}
