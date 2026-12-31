// default package

import android.os.SystemClock;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class cd4 {
    public final wb3 a;
    public vc4 b;
    public long c;
    public boolean d;
    public boolean e;
    public boolean f;
    public e g;

    public cd4(lq3 lq3Var, wb3 wb3Var) {
        this.a = wb3Var;
    }

    public final void a(vc4 vc4Var, boolean z, boolean z2) {
        b();
        this.b = vc4Var;
        this.c = SystemClock.uptimeMillis();
        this.d = z;
        this.e = z && z2;
        this.g = null;
        this.f = true;
    }

    public final void b() {
        vc4 vc4Var = this.b;
        if (vc4Var != null) {
            this.b = null;
            Integer valueOf = this.e ? Integer.valueOf((int) (SystemClock.uptimeMillis() - this.c)) : null;
            String str = this.a.b;
            if (vc4Var == sc4.i) {
                sc4.i = null;
            }
            vc4Var.i = valueOf;
            if (str != null) {
                sc4.e.postRunnable(new oc4(str, vc4Var, (byte) 0));
            }
        }
    }

    public final void c(boolean z, boolean z2, boolean z3, e eVar) {
        boolean z4 = false;
        boolean z5 = this.b != null && SystemClock.uptimeMillis() - this.c >= 3600000;
        vc4 vc4Var = this.b;
        if (vc4Var != null && (!z || z5)) {
            this.e = true;
        }
        if (vc4Var != null && !z && this.g == null) {
            this.g = eVar;
        }
        e eVar2 = this.g;
        if (eVar2 != null && eVar != eVar2) {
            z4 = true;
        }
        if (vc4Var != null && this.e && (z5 || (!this.d ? !((!z2 || this.f) && !z4) : !z3))) {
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
