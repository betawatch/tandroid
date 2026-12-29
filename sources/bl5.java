// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class bl5 extends mz2 implements hh3 {
    public final Handler c;
    public final boolean d;
    public final bl5 e;

    public bl5(Handler handler, boolean z) {
        this.c = handler;
        this.d = z;
        this.e = z ? this : new bl5(handler, true);
    }

    @Override // hh3
    public final us3 a(long j, uqe uqeVar, jz2 jz2Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(uqeVar, j)) {
            return new al5(this, uqeVar, (byte) 0);
        }
        i(jz2Var, uqeVar);
        return lw7.a;
    }

    @Override // hh3
    public final void b(long j, mc1 mc1Var) {
        trg trgVar = new trg((Object) mc1Var, (Object) this, (byte) 5);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(trgVar, j)) {
            mc1Var.u(new j43(this, trgVar, (byte) 3));
        } else {
            i(mc1Var.e, trgVar);
        }
    }

    @Override // mz2
    public final void d(jz2 jz2Var, Runnable runnable) {
        if (this.c.post(runnable)) {
            return;
        }
        i(jz2Var, runnable);
    }

    @Override // mz2
    public final boolean e(jz2 jz2Var) {
        return (this.d && vy5.a(Looper.myLooper(), this.c.getLooper())) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof bl5)) {
            return false;
        }
        bl5 bl5Var = (bl5) obj;
        return bl5Var.c == this.c && bl5Var.d == this.d;
    }

    public final int hashCode() {
        return System.identityHashCode(this.c) ^ (this.d ? 1231 : 1237);
    }

    public final void i(jz2 jz2Var, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        i26 i26Var = (i26) jz2Var.get(lo7.b);
        if (i26Var != null) {
            i26Var.cancel(cancellationException);
        }
        kf3 kf3Var = rs3.a;
        ie3.c.d(jz2Var, runnable);
    }

    @Override // mz2
    public final String toString() {
        bl5 bl5Var;
        String str;
        kf3 kf3Var = rs3.a;
        bl5 bl5Var2 = sq6.a;
        if (this == bl5Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                bl5Var = bl5Var2.e;
            } catch (UnsupportedOperationException unused) {
                bl5Var = null;
            }
            str = this == bl5Var ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String handler = this.c.toString();
        return this.d ? sh4.q(handler, ".immediate") : handler;
    }
}
