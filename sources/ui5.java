// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ui5 extends rz2 implements bg3 {
    public final Handler c;
    public final boolean d;
    public final ui5 e;

    public ui5(Handler handler, boolean z) {
        this.c = handler;
        this.d = z;
        this.e = z ? this : new ui5(handler, true);
    }

    @Override // bg3
    public final lr3 a(long j, h0c h0cVar, oz2 oz2Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(h0cVar, j)) {
            return new ti5(this, h0cVar, (byte) 0);
        }
        f(oz2Var, h0cVar);
        return gt7.a;
    }

    @Override // bg3
    public final void b(long j, bc1 bc1Var) {
        xyd xydVar = new xyd(bc1Var, this, (byte) 5);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(xydVar, j)) {
            bc1Var.u(new o43(this, xydVar, (byte) 3));
        } else {
            f(bc1Var.e, xydVar);
        }
    }

    @Override // rz2
    public final void c(oz2 oz2Var, Runnable runnable) {
        if (this.c.post(runnable)) {
            return;
        }
        f(oz2Var, runnable);
    }

    @Override // rz2
    public final boolean d(oz2 oz2Var) {
        return (this.d && dw5.a(Looper.myLooper(), this.c.getLooper())) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ui5)) {
            return false;
        }
        ui5 ui5Var = (ui5) obj;
        return ui5Var.c == this.c && ui5Var.d == this.d;
    }

    public final void f(oz2 oz2Var, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        rz5 rz5Var = (rz5) oz2Var.get(zj5.c);
        if (rz5Var != null) {
            rz5Var.cancel(cancellationException);
        }
        ve3 ve3Var = ir3.a;
        vd3.c.c(oz2Var, runnable);
    }

    public final int hashCode() {
        return System.identityHashCode(this.c) ^ (this.d ? 1231 : 1237);
    }

    @Override // rz2
    public final String toString() {
        ui5 ui5Var;
        String str;
        ve3 ve3Var = ir3.a;
        ui5 ui5Var2 = qn6.a;
        if (this == ui5Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                ui5Var = ui5Var2.e;
            } catch (UnsupportedOperationException unused) {
                ui5Var = null;
            }
            str = this == ui5Var ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String handler = this.c.toString();
        return this.d ? xg4.o(handler, ".immediate") : handler;
    }
}
