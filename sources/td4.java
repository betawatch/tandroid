// default package

import android.os.SystemClock;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class td4 {
    public final ed4 a;
    public nd4 b;
    public long c;
    public boolean d;
    public boolean e;
    public boolean f;
    public e g;

    public td4(du3 du3Var, ed4 ed4Var) {
        this.a = ed4Var;
    }

    public final void a(nd4 nd4Var, boolean z, boolean z2) {
        b();
        this.b = nd4Var;
        this.c = SystemClock.uptimeMillis();
        this.d = z;
        this.e = z && z2;
        this.g = null;
        this.f = true;
    }

    public final void b() {
        nd4 nd4Var = this.b;
        if (nd4Var != null) {
            this.b = null;
            Integer valueOf = this.e ? Integer.valueOf((int) (SystemClock.uptimeMillis() - this.c)) : null;
            String str = this.a.b;
            if (nd4Var == kd4.h) {
                kd4.h = null;
            }
            nd4Var.i = valueOf;
            if (str != null) {
                kd4.e.postRunnable(new dd4(str, nd4Var, (byte) 0));
            }
        }
    }

    public final void c(boolean z, boolean z2, boolean z3, e eVar) {
        boolean z4 = false;
        boolean z5 = this.b != null && SystemClock.uptimeMillis() - this.c >= 3600000;
        nd4 nd4Var = this.b;
        if (nd4Var != null && (!z || z5)) {
            this.e = true;
        }
        if (nd4Var != null && !z && this.g == null) {
            this.g = eVar;
        }
        e eVar2 = this.g;
        if (eVar2 != null && eVar != eVar2) {
            z4 = true;
        }
        if (nd4Var != null && this.e && (z5 || (!this.d ? !((!z2 || this.f) && !z4) : !z3))) {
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
