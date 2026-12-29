// default package

import android.os.SystemClock;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ff4 {
    public final ld3 a;
    public ye4 b;
    public long c;
    public boolean d;
    public boolean e;
    public boolean f;
    public e g;

    public ff4(bs3 bs3Var, ld3 ld3Var) {
        this.a = ld3Var;
    }

    public final void a(ye4 ye4Var, boolean z, boolean z2) {
        b();
        this.b = ye4Var;
        this.c = SystemClock.uptimeMillis();
        this.d = z;
        this.e = z && z2;
        this.g = null;
        this.f = true;
    }

    public final void b() {
        ye4 ye4Var = this.b;
        if (ye4Var != null) {
            this.b = null;
            Integer valueOf = this.e ? Integer.valueOf((int) (SystemClock.uptimeMillis() - this.c)) : null;
            String str = this.a.b;
            if (ye4Var == ve4.i) {
                ve4.i = null;
            }
            ye4Var.i = valueOf;
            if (str != null) {
                ve4.e.postRunnable(new pe4(str, ye4Var, (byte) 0));
            }
        }
    }

    public final void c(boolean z, boolean z2, boolean z3, e eVar) {
        boolean z4 = false;
        boolean z5 = this.b != null && SystemClock.uptimeMillis() - this.c >= 3600000;
        ye4 ye4Var = this.b;
        if (ye4Var != null && (!z || z5)) {
            this.e = true;
        }
        if (ye4Var != null && !z && this.g == null) {
            this.g = eVar;
        }
        e eVar2 = this.g;
        if (eVar2 != null && eVar != eVar2) {
            z4 = true;
        }
        if (ye4Var != null && this.e && (z5 || (!this.d ? !((!z2 || this.f) && !z4) : !z3))) {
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
