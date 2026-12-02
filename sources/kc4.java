// default package

import android.os.SystemClock;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class kc4 {
    public final vb4 a;
    public ec4 b;
    public long c;
    public boolean d;
    public boolean e;
    public boolean f;
    public e g;

    public kc4(dt3 dt3Var, vb4 vb4Var) {
        this.a = vb4Var;
    }

    public final void a(ec4 ec4Var, boolean z, boolean z2) {
        b();
        this.b = ec4Var;
        this.c = SystemClock.uptimeMillis();
        this.d = z;
        this.e = z && z2;
        this.g = null;
        this.f = true;
    }

    public final void b() {
        ec4 ec4Var = this.b;
        if (ec4Var != null) {
            this.b = null;
            Integer valueOf = this.e ? Integer.valueOf((int) (SystemClock.uptimeMillis() - this.c)) : null;
            String str = this.a.b;
            if (ec4Var == bc4.h) {
                bc4.h = null;
            }
            ec4Var.i = valueOf;
            if (str != null) {
                bc4.e.postRunnable(new ub4(str, ec4Var, (byte) 0));
            }
        }
    }

    public final void c(boolean z, boolean z2, boolean z3, e eVar) {
        boolean z4 = false;
        boolean z5 = this.b != null && SystemClock.uptimeMillis() - this.c >= 3600000;
        ec4 ec4Var = this.b;
        if (ec4Var != null && (!z || z5)) {
            this.e = true;
        }
        if (ec4Var != null && !z && this.g == null) {
            this.g = eVar;
        }
        e eVar2 = this.g;
        if (eVar2 != null && eVar != eVar2) {
            z4 = true;
        }
        if (ec4Var != null && this.e && (z5 || (!this.d ? !((!z2 || this.f) && !z4) : !z3))) {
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
