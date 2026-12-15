// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class sk5 extends g03 implements rg3 {
    public final Handler c;
    public final boolean d;
    public final sk5 e;

    public sk5(Handler handler, boolean z) {
        this.c = handler;
        this.d = z;
        this.e = z ? this : new sk5(handler, true);
    }

    @Override // rg3
    public final bs3 a(long j, n2c n2cVar, d03 d03Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(n2cVar, j)) {
            return new rk5(this, n2cVar, (byte) 0);
        }
        f(d03Var, n2cVar);
        return vu7.a;
    }

    @Override // rg3
    public final void b(long j, jc1 jc1Var) {
        b1e b1eVar = new b1e(jc1Var, this, (byte) 5);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(b1eVar, j)) {
            jc1Var.u(new g53(this, b1eVar, (byte) 3));
        } else {
            f(jc1Var.e, b1eVar);
        }
    }

    @Override // g03
    public final void c(d03 d03Var, Runnable runnable) {
        if (this.c.post(runnable)) {
            return;
        }
        f(d03Var, runnable);
    }

    @Override // g03
    public final boolean d(d03 d03Var) {
        return (this.d && by5.a(Looper.myLooper(), this.c.getLooper())) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof sk5)) {
            return false;
        }
        sk5 sk5Var = (sk5) obj;
        return sk5Var.c == this.c && sk5Var.d == this.d;
    }

    public final void f(d03 d03Var, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        p16 p16Var = (p16) d03Var.get(xl5.c);
        if (p16Var != null) {
            p16Var.cancel(cancellationException);
        }
        mf3 mf3Var = yr3.a;
        me3.c.c(d03Var, runnable);
    }

    public final int hashCode() {
        return System.identityHashCode(this.c) ^ (this.d ? 1231 : 1237);
    }

    @Override // g03
    public final String toString() {
        sk5 sk5Var;
        String str;
        mf3 mf3Var = yr3.a;
        sk5 sk5Var2 = qp6.a;
        if (this == sk5Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                sk5Var = sk5Var2.e;
            } catch (UnsupportedOperationException unused) {
                sk5Var = null;
            }
            str = this == sk5Var ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String handler = this.c.toString();
        return this.d ? go4.o(handler, ".immediate") : handler;
    }
}
