// default package

import android.os.SystemClock;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ne4 {
    public final yd4 a;
    public he4 b;
    public long c;
    public boolean d;
    public boolean e;
    public boolean f;
    public e g;

    public ne4(wu3 wu3Var, yd4 yd4Var) {
        this.a = yd4Var;
    }

    public final void a(he4 he4Var, boolean z, boolean z2) {
        b();
        this.b = he4Var;
        this.c = SystemClock.uptimeMillis();
        this.d = z;
        this.e = z && z2;
        this.g = null;
        this.f = true;
    }

    public final void b() {
        he4 he4Var = this.b;
        if (he4Var != null) {
            this.b = null;
            Integer valueOf = this.e ? Integer.valueOf((int) (SystemClock.uptimeMillis() - this.c)) : null;
            String str = this.a.b;
            if (he4Var == ee4.h) {
                ee4.h = null;
            }
            he4Var.i = valueOf;
            if (str != null) {
                ee4.e.postRunnable(new xd4(str, he4Var, (byte) 0));
            }
        }
    }

    public final void c(boolean z, boolean z2, boolean z3, e eVar) {
        boolean z4 = false;
        boolean z5 = this.b != null && SystemClock.uptimeMillis() - this.c >= 3600000;
        he4 he4Var = this.b;
        if (he4Var != null && (!z || z5)) {
            this.e = true;
        }
        if (he4Var != null && !z && this.g == null) {
            this.g = eVar;
        }
        e eVar2 = this.g;
        if (eVar2 != null && eVar != eVar2) {
            z4 = true;
        }
        if (he4Var != null && this.e && (z5 || (!this.d ? !((!z2 || this.f) && !z4) : !z3))) {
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
