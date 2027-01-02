// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class dg5 extends xw2 implements me3 {
    public final Handler c;
    public final boolean d;
    public final dg5 e;

    public dg5(Handler handler, boolean z) {
        this.c = handler;
        this.d = z;
        this.e = z ? this : new dg5(handler, true);
    }

    @Override // me3
    public final vp3 a(long j, vze vzeVar, uw2 uw2Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(vzeVar, j)) {
            return new cg5(this, vzeVar, (byte) 0);
        }
        i(uw2Var, vzeVar);
        return pp7.a;
    }

    @Override // me3
    public final void b(long j, rb1 rb1Var) {
        azg azgVar = new azg((Object) rb1Var, (Object) this, (byte) 5);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(azgVar, j)) {
            rb1Var.u(new r13(this, azgVar, (byte) 3));
        } else {
            i(rb1Var.e, azgVar);
        }
    }

    @Override // xw2
    public final void d(uw2 uw2Var, Runnable runnable) {
        if (this.c.post(runnable)) {
            return;
        }
        i(uw2Var, runnable);
    }

    @Override // xw2
    public final boolean e(uw2 uw2Var) {
        return (this.d && mt5.a(Looper.myLooper(), this.c.getLooper())) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof dg5)) {
            return false;
        }
        dg5 dg5Var = (dg5) obj;
        return dg5Var.c == this.c && dg5Var.d == this.d;
    }

    public final int hashCode() {
        return System.identityHashCode(this.c) ^ (this.d ? 1231 : 1237);
    }

    public final void i(uw2 uw2Var, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        vw5 vw5Var = (vw5) uw2Var.get(qh7.c);
        if (vw5Var != null) {
            vw5Var.cancel(cancellationException);
        }
        oc3 oc3Var = sp3.a;
        nb3.c.d(uw2Var, runnable);
    }

    @Override // xw2
    public final String toString() {
        dg5 dg5Var;
        String str;
        oc3 oc3Var = sp3.a;
        dg5 dg5Var2 = xk6.a;
        if (this == dg5Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                dg5Var = dg5Var2.e;
            } catch (UnsupportedOperationException unused) {
                dg5Var = null;
            }
            str = this == dg5Var ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String handler = this.c.toString();
        return this.d ? vd4.r(handler, ".immediate") : handler;
    }
}
