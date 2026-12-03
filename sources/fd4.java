// default package

import android.os.SystemClock;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class fd4 {
    public final pc4 a;
    public yc4 b;
    public long c;
    public boolean d;
    public boolean e;
    public boolean f;
    public e g;

    public fd4(xt3 xt3Var, pc4 pc4Var) {
        this.a = pc4Var;
    }

    public final void a(yc4 yc4Var, boolean z, boolean z2) {
        b();
        this.b = yc4Var;
        this.c = SystemClock.uptimeMillis();
        this.d = z;
        this.e = z && z2;
        this.g = null;
        this.f = true;
    }

    public final void b() {
        yc4 yc4Var = this.b;
        if (yc4Var != null) {
            this.b = null;
            Integer valueOf = this.e ? Integer.valueOf((int) (SystemClock.uptimeMillis() - this.c)) : null;
            String str = this.a.b;
            if (yc4Var == vc4.h) {
                vc4.h = null;
            }
            yc4Var.i = valueOf;
            if (str != null) {
                vc4.e.postRunnable(new oc4(str, yc4Var, (byte) 0));
            }
        }
    }

    public final void c(boolean z, boolean z2, boolean z3, e eVar) {
        boolean z4 = false;
        boolean z5 = this.b != null && SystemClock.uptimeMillis() - this.c >= 3600000;
        yc4 yc4Var = this.b;
        if (yc4Var != null && (!z || z5)) {
            this.e = true;
        }
        if (yc4Var != null && !z && this.g == null) {
            this.g = eVar;
        }
        e eVar2 = this.g;
        if (eVar2 != null && eVar != eVar2) {
            z4 = true;
        }
        if (yc4Var != null && this.e && (z5 || (!this.d ? !((!z2 || this.f) && !z4) : !z3))) {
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
