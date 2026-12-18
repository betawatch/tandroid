// default package

import android.os.SystemClock;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ai4 {
    public final lf3 a;
    public th4 b;
    public long c;
    public boolean d;
    public boolean e;
    public boolean f;
    public e g;

    public ai4(au3 au3Var, lf3 lf3Var) {
        this.a = lf3Var;
    }

    public final void a(th4 th4Var, boolean z, boolean z2) {
        b();
        this.b = th4Var;
        this.c = SystemClock.uptimeMillis();
        this.d = z;
        this.e = z && z2;
        this.g = null;
        this.f = true;
    }

    public final void b() {
        th4 th4Var = this.b;
        if (th4Var != null) {
            this.b = null;
            Integer valueOf = this.e ? Integer.valueOf((int) (SystemClock.uptimeMillis() - this.c)) : null;
            String str = this.a.b;
            if (th4Var == qh4.h) {
                qh4.h = null;
            }
            th4Var.i = valueOf;
            if (str != null) {
                qh4.e.postRunnable(new kh4(str, th4Var, (byte) 0));
            }
        }
    }

    public final void c(boolean z, boolean z2, boolean z3, e eVar) {
        boolean z4 = false;
        boolean z5 = this.b != null && SystemClock.uptimeMillis() - this.c >= 3600000;
        th4 th4Var = this.b;
        if (th4Var != null && (!z || z5)) {
            this.e = true;
        }
        if (th4Var != null && !z && this.g == null) {
            this.g = eVar;
        }
        e eVar2 = this.g;
        if (eVar2 != null && eVar != eVar2) {
            z4 = true;
        }
        if (th4Var != null && this.e && (z5 || (!this.d ? !((!z2 || this.f) && !z4) : !z3))) {
            b();
        }
        this.f = z2;
    }

    public final void d(long j) {
        if (this.b != null) {
            if (!(this.d && this.e) && j >= this.c + 1000) {
                b();
            }
        }
    }
}
