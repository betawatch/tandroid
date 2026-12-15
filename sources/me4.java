// default package

import android.os.SystemClock;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class me4 {
    public final xd4 a;
    public ge4 b;
    public long c;
    public boolean d;
    public boolean e;
    public boolean f;
    public e g;

    public me4(vu3 vu3Var, xd4 xd4Var) {
        this.a = xd4Var;
    }

    public final void a(ge4 ge4Var, boolean z, boolean z2) {
        b();
        this.b = ge4Var;
        this.c = SystemClock.uptimeMillis();
        this.d = z;
        this.e = z && z2;
        this.g = null;
        this.f = true;
    }

    public final void b() {
        ge4 ge4Var = this.b;
        if (ge4Var != null) {
            this.b = null;
            Integer valueOf = this.e ? Integer.valueOf((int) (SystemClock.uptimeMillis() - this.c)) : null;
            String str = this.a.b;
            if (ge4Var == de4.h) {
                de4.h = null;
            }
            ge4Var.i = valueOf;
            if (str != null) {
                de4.e.postRunnable(new wd4(str, ge4Var, (byte) 0));
            }
        }
    }

    public final void c(boolean z, boolean z2, boolean z3, e eVar) {
        boolean z4 = false;
        boolean z5 = this.b != null && SystemClock.uptimeMillis() - this.c >= 3600000;
        ge4 ge4Var = this.b;
        if (ge4Var != null && (!z || z5)) {
            this.e = true;
        }
        if (ge4Var != null && !z && this.g == null) {
            this.g = eVar;
        }
        e eVar2 = this.g;
        if (eVar2 != null && eVar != eVar2) {
            z4 = true;
        }
        if (ge4Var != null && this.e && (z5 || (!this.d ? !((!z2 || this.f) && !z4) : !z3))) {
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
