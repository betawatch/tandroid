// default package

import android.os.SystemClock;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class qb4 {
    public final bb4 a;
    public kb4 b;
    public long c;
    public boolean d;
    public boolean e;
    public boolean f;
    public e g;

    public qb4(et3 et3Var, bb4 bb4Var) {
        this.a = bb4Var;
    }

    public final void a(kb4 kb4Var, boolean z, boolean z2) {
        b();
        this.b = kb4Var;
        this.c = SystemClock.uptimeMillis();
        this.d = z;
        this.e = z && z2;
        this.g = null;
        this.f = true;
    }

    public final void b() {
        kb4 kb4Var = this.b;
        if (kb4Var != null) {
            this.b = null;
            Integer valueOf = this.e ? Integer.valueOf((int) (SystemClock.uptimeMillis() - this.c)) : null;
            String str = this.a.b;
            if (kb4Var == hb4.h) {
                hb4.h = null;
            }
            kb4Var.i = valueOf;
            if (str != null) {
                hb4.e.postRunnable(new ab4(str, kb4Var, (byte) 0));
            }
        }
    }

    public final void c(boolean z, boolean z2, boolean z3, e eVar) {
        boolean z4 = false;
        boolean z5 = this.b != null && SystemClock.uptimeMillis() - this.c >= 3600000;
        kb4 kb4Var = this.b;
        if (kb4Var != null && (!z || z5)) {
            this.e = true;
        }
        if (kb4Var != null && !z && this.g == null) {
            this.g = eVar;
        }
        e eVar2 = this.g;
        if (eVar2 != null && eVar != eVar2) {
            z4 = true;
        }
        if (kb4Var != null && this.e && (z5 || (!this.d ? !((!z2 || this.f) && !z4) : !z3))) {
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
