// default package

import android.os.SystemClock;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class pd4 {
    public final ad4 a;
    public jd4 b;
    public long c;
    public boolean d;
    public boolean e;
    public boolean f;
    public e g;

    public pd4(zt3 zt3Var, ad4 ad4Var) {
        this.a = ad4Var;
    }

    public final void a(jd4 jd4Var, boolean z, boolean z2) {
        b();
        this.b = jd4Var;
        this.c = SystemClock.uptimeMillis();
        this.d = z;
        this.e = z && z2;
        this.g = null;
        this.f = true;
    }

    public final void b() {
        jd4 jd4Var = this.b;
        if (jd4Var != null) {
            this.b = null;
            Integer valueOf = this.e ? Integer.valueOf((int) (SystemClock.uptimeMillis() - this.c)) : null;
            String str = this.a.b;
            if (jd4Var == gd4.h) {
                gd4.h = null;
            }
            jd4Var.i = valueOf;
            if (str != null) {
                gd4.e.postRunnable(new zc4(str, jd4Var, (byte) 0));
            }
        }
    }

    public final void c(boolean z, boolean z2, boolean z3, e eVar) {
        boolean z4 = false;
        boolean z5 = this.b != null && SystemClock.uptimeMillis() - this.c >= 3600000;
        jd4 jd4Var = this.b;
        if (jd4Var != null && (!z || z5)) {
            this.e = true;
        }
        if (jd4Var != null && !z && this.g == null) {
            this.g = eVar;
        }
        e eVar2 = this.g;
        if (eVar2 != null && eVar != eVar2) {
            z4 = true;
        }
        if (jd4Var != null && this.e && (z5 || (!this.d ? !((!z2 || this.f) && !z4) : !z3))) {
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
