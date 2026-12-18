// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class pp5 extends l13 implements fj3 {
    public final Handler c;
    public final boolean d;
    public final pp5 e;

    public pp5(Handler handler, boolean z) {
        this.c = handler;
        this.d = z;
        this.e = z ? this : new pp5(handler, true);
    }

    @Override // fj3
    public final tu3 a(long j, ibc ibcVar, i13 i13Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(ibcVar, j)) {
            return new op5(this, ibcVar, (byte) 0);
        }
        h(i13Var, ibcVar);
        return b18.a;
    }

    @Override // fj3
    public final void b(long j, ad1 ad1Var) {
        vbe vbeVar = new vbe((Object) ad1Var, (Object) this, (byte) 5);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(vbeVar, j)) {
            ad1Var.u(new k63(this, vbeVar, (byte) 3));
        } else {
            h(ad1Var.e, vbeVar);
        }
    }

    @Override // l13
    public final void c(i13 i13Var, Runnable runnable) {
        if (this.c.post(runnable)) {
            return;
        }
        h(i13Var, runnable);
    }

    @Override // l13
    public final boolean d(i13 i13Var) {
        return (this.d && j36.a(Looper.myLooper(), this.c.getLooper())) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof pp5)) {
            return false;
        }
        pp5 pp5Var = (pp5) obj;
        return pp5Var.c == this.c && pp5Var.d == this.d;
    }

    public final void h(i13 i13Var, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        z66 z66Var = (z66) i13Var.get(bt7.b);
        if (z66Var != null) {
            z66Var.cancel(cancellationException);
        }
        ih3 ih3Var = qu3.a;
        gg3.c.c(i13Var, runnable);
    }

    public final int hashCode() {
        return System.identityHashCode(this.c) ^ (this.d ? 1231 : 1237);
    }

    @Override // l13
    public final String toString() {
        pp5 pp5Var;
        String str;
        ih3 ih3Var = qu3.a;
        pp5 pp5Var2 = cv6.a;
        if (this == pp5Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                pp5Var = pp5Var2.e;
            } catch (UnsupportedOperationException unused) {
                pp5Var = null;
            }
            str = this == pp5Var ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String handler = this.c.toString();
        return this.d ? nk4.q(handler, ".immediate") : handler;
    }
}
