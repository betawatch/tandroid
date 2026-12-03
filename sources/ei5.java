// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ei5 extends mz2 implements vf3 {
    public final Handler c;
    public final boolean d;
    public final ei5 e;

    public ei5(Handler handler, boolean z) {
        this.c = handler;
        this.d = z;
        this.e = z ? this : new ei5(handler, true);
    }

    @Override // vf3
    public final fr3 a(long j, kyb kybVar, jz2 jz2Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(kybVar, j)) {
            return new di5(this, kybVar, (byte) 0);
        }
        f(jz2Var, kybVar);
        return lr7.a;
    }

    @Override // vf3
    public final void b(long j, vb1 vb1Var) {
        cxd cxdVar = new cxd(vb1Var, this, (byte) 5);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(cxdVar, j)) {
            vb1Var.u(new k43(this, cxdVar, (byte) 3));
        } else {
            f(vb1Var.e, cxdVar);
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
        return (this.d && ov5.a(Looper.myLooper(), this.c.getLooper())) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ei5)) {
            return false;
        }
        ei5 ei5Var = (ei5) obj;
        return ei5Var.c == this.c && ei5Var.d == this.d;
    }

    public final void f(jz2 jz2Var, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        az5 az5Var = (az5) jz2Var.get(jj5.c);
        if (az5Var != null) {
            az5Var.cancel(cancellationException);
        }
        pe3 pe3Var = cr3.a;
        pd3.c.c(jz2Var, runnable);
    }

    public final int hashCode() {
        return System.identityHashCode(this.c) ^ (this.d ? 1231 : 1237);
    }

    @Override // mz2
    public final String toString() {
        ei5 ei5Var;
        String str;
        pe3 pe3Var = cr3.a;
        ei5 ei5Var2 = ym6.a;
        if (this == ei5Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                ei5Var = ei5Var2.e;
            } catch (UnsupportedOperationException unused) {
                ei5Var = null;
            }
            str = this == ei5Var ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String handler = this.c.toString();
        return this.d ? ig4.o(handler, ".immediate") : handler;
    }
}
