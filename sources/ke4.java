// default package

import android.os.SystemClock;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ke4 {
    public final vd4 a;
    public ee4 b;
    public long c;
    public boolean d;
    public boolean e;
    public boolean f;
    public e g;

    public ke4(tu3 tu3Var, vd4 vd4Var) {
        this.a = vd4Var;
    }

    public final void a(ee4 ee4Var, boolean z, boolean z2) {
        b();
        this.b = ee4Var;
        this.c = SystemClock.uptimeMillis();
        this.d = z;
        this.e = z && z2;
        this.g = null;
        this.f = true;
    }

    public final void b() {
        ee4 ee4Var = this.b;
        if (ee4Var != null) {
            this.b = null;
            Integer valueOf = this.e ? Integer.valueOf((int) (SystemClock.uptimeMillis() - this.c)) : null;
            String str = this.a.b;
            if (ee4Var == be4.h) {
                be4.h = null;
            }
            ee4Var.i = valueOf;
            if (str != null) {
                be4.e.postRunnable(new ud4(str, ee4Var, (byte) 0));
            }
        }
    }

    public final void c(boolean z, boolean z2, boolean z3, e eVar) {
        boolean z4 = false;
        boolean z5 = this.b != null && SystemClock.uptimeMillis() - this.c >= 3600000;
        ee4 ee4Var = this.b;
        if (ee4Var != null && (!z || z5)) {
            this.e = true;
        }
        if (ee4Var != null && !z && this.g == null) {
            this.g = eVar;
        }
        e eVar2 = this.g;
        if (eVar2 != null && eVar != eVar2) {
            z4 = true;
        }
        if (ee4Var != null && this.e && (z5 || (!this.d ? !((!z2 || this.f) && !z4) : !z3))) {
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
