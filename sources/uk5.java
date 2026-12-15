// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class uk5 extends g03 implements rg3 {
    public final Handler c;
    public final boolean d;
    public final uk5 e;

    public uk5(Handler handler, boolean z) {
        this.c = handler;
        this.d = z;
        this.e = z ? this : new uk5(handler, true);
    }

    @Override // rg3
    public final ds3 a(long j, v2c v2cVar, d03 d03Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(v2cVar, j)) {
            return new tk5(this, v2cVar, (byte) 0);
        }
        f(d03Var, v2cVar);
        return yu7.a;
    }

    @Override // rg3
    public final void b(long j, jc1 jc1Var) {
        l1e l1eVar = new l1e(jc1Var, this, (byte) 5);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(l1eVar, j)) {
            jc1Var.u(new g53(this, l1eVar, (byte) 3));
        } else {
            f(jc1Var.e, l1eVar);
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
        return (this.d && dy5.a(Looper.myLooper(), this.c.getLooper())) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof uk5)) {
            return false;
        }
        uk5 uk5Var = (uk5) obj;
        return uk5Var.c == this.c && uk5Var.d == this.d;
    }

    public final void f(d03 d03Var, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        r16 r16Var = (r16) d03Var.get(zl5.c);
        if (r16Var != null) {
            r16Var.cancel(cancellationException);
        }
        mf3 mf3Var = as3.a;
        me3.c.c(d03Var, runnable);
    }

    public final int hashCode() {
        return System.identityHashCode(this.c) ^ (this.d ? 1231 : 1237);
    }

    @Override // g03
    public final String toString() {
        uk5 uk5Var;
        String str;
        mf3 mf3Var = as3.a;
        uk5 uk5Var2 = sp6.a;
        if (this == uk5Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                uk5Var = uk5Var2.e;
            } catch (UnsupportedOperationException unused) {
                uk5Var = null;
            }
            str = this == uk5Var ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String handler = this.c.toString();
        return this.d ? io4.o(handler, ".immediate") : handler;
    }
}
