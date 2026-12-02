// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class fi5 extends mz2 implements vf3 {
    public final Handler c;
    public final boolean d;
    public final fi5 e;

    public fi5(Handler handler, boolean z) {
        this.c = handler;
        this.d = z;
        this.e = z ? this : new fi5(handler, true);
    }

    @Override // vf3
    public final fr3 a(long j, lyb lybVar, jz2 jz2Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(lybVar, j)) {
            return new ei5(this, lybVar, (byte) 0);
        }
        f(jz2Var, lybVar);
        return mr7.a;
    }

    @Override // vf3
    public final void b(long j, vb1 vb1Var) {
        dxd dxdVar = new dxd(vb1Var, this, (byte) 5);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(dxdVar, j)) {
            vb1Var.u(new k43(this, dxdVar, (byte) 3));
        } else {
            f(vb1Var.e, dxdVar);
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
        return (this.d && pv5.a(Looper.myLooper(), this.c.getLooper())) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof fi5)) {
            return false;
        }
        fi5 fi5Var = (fi5) obj;
        return fi5Var.c == this.c && fi5Var.d == this.d;
    }

    public final void f(jz2 jz2Var, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        bz5 bz5Var = (bz5) jz2Var.get(kj5.c);
        if (bz5Var != null) {
            bz5Var.cancel(cancellationException);
        }
        pe3 pe3Var = cr3.a;
        pd3.c.c(jz2Var, runnable);
    }

    public final int hashCode() {
        return System.identityHashCode(this.c) ^ (this.d ? 1231 : 1237);
    }

    @Override // mz2
    public final String toString() {
        fi5 fi5Var;
        String str;
        pe3 pe3Var = cr3.a;
        fi5 fi5Var2 = zm6.a;
        if (this == fi5Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                fi5Var = fi5Var2.e;
            } catch (UnsupportedOperationException unused) {
                fi5Var = null;
            }
            str = this == fi5Var ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String handler = this.c.toString();
        return this.d ? jg4.o(handler, ".immediate") : handler;
    }
}
