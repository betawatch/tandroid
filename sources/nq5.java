// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class nq5 extends f23 implements bk3 {
    public final Handler c;
    public final boolean d;
    public final nq5 e;

    public nq5(Handler handler, boolean z) {
        this.c = handler;
        this.d = z;
        this.e = z ? this : new nq5(handler, true);
    }

    @Override // bk3
    public final uv3 a(long j, rwd rwdVar, c23 c23Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(rwdVar, j)) {
            return new mq5(this, rwdVar, (byte) 0);
        }
        i(c23Var, rwdVar);
        return k28.a;
    }

    @Override // bk3
    public final void b(long j, td1 td1Var) {
        sxf sxfVar = new sxf((Object) td1Var, (Object) this, (byte) 5);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(sxfVar, j)) {
            td1Var.u(new f73(this, sxfVar, (byte) 3));
        } else {
            i(td1Var.e, sxfVar);
        }
    }

    @Override // f23
    public final void d(c23 c23Var, Runnable runnable) {
        if (this.c.post(runnable)) {
            return;
        }
        i(c23Var, runnable);
    }

    @Override // f23
    public final boolean e(c23 c23Var) {
        return (this.d && i46.a(Looper.myLooper(), this.c.getLooper())) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof nq5)) {
            return false;
        }
        nq5 nq5Var = (nq5) obj;
        return nq5Var.c == this.c && nq5Var.d == this.d;
    }

    public final int hashCode() {
        return System.identityHashCode(this.c) ^ (this.d ? 1231 : 1237);
    }

    public final void i(c23 c23Var, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        z76 z76Var = (z76) c23Var.get(ju7.b);
        if (z76Var != null) {
            z76Var.cancel(cancellationException);
        }
        di3 di3Var = rv3.a;
        ch3.c.d(c23Var, runnable);
    }

    @Override // f23
    public final String toString() {
        nq5 nq5Var;
        String str;
        di3 di3Var = rv3.a;
        nq5 nq5Var2 = fw6.a;
        if (this == nq5Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                nq5Var = nq5Var2.e;
            } catch (UnsupportedOperationException unused) {
                nq5Var = null;
            }
            str = this == nq5Var ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String handler = this.c.toString();
        return this.d ? kl4.q(handler, ".immediate") : handler;
    }
}
