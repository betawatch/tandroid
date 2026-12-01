// default package

import android.os.SystemClock;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class lc4 {
    public final wb4 a;
    public fc4 b;
    public long c;
    public boolean d;
    public boolean e;
    public boolean f;
    public e g;

    public lc4(et3 et3Var, wb4 wb4Var) {
        this.a = wb4Var;
    }

    public final void a(fc4 fc4Var, boolean z, boolean z2) {
        b();
        this.b = fc4Var;
        this.c = SystemClock.uptimeMillis();
        this.d = z;
        this.e = z && z2;
        this.g = null;
        this.f = true;
    }

    public final void b() {
        fc4 fc4Var = this.b;
        if (fc4Var != null) {
            this.b = null;
            Integer valueOf = this.e ? Integer.valueOf((int) (SystemClock.uptimeMillis() - this.c)) : null;
            String str = this.a.b;
            if (fc4Var == cc4.h) {
                cc4.h = null;
            }
            fc4Var.i = valueOf;
            if (str != null) {
                cc4.e.postRunnable(new vb4(str, fc4Var, (byte) 0));
            }
        }
    }

    public final void c(boolean z, boolean z2, boolean z3, e eVar) {
        boolean z4 = false;
        boolean z5 = this.b != null && SystemClock.uptimeMillis() - this.c >= 3600000;
        fc4 fc4Var = this.b;
        if (fc4Var != null && (!z || z5)) {
            this.e = true;
        }
        if (fc4Var != null && !z && this.g == null) {
            this.g = eVar;
        }
        e eVar2 = this.g;
        if (eVar2 != null && eVar != eVar2) {
            z4 = true;
        }
        if (fc4Var != null && this.e && (z5 || (!this.d ? !((!z2 || this.f) && !z4) : !z3))) {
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
