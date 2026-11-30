// default package

import android.os.SystemClock;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class pb4 {
    public final ab4 a;
    public jb4 b;
    public long c;
    public boolean d;
    public boolean e;
    public boolean f;
    public e g;

    public pb4(js3 js3Var, ab4 ab4Var) {
        this.a = ab4Var;
    }

    public final void a(jb4 jb4Var, boolean z, boolean z2) {
        b();
        this.b = jb4Var;
        this.c = SystemClock.uptimeMillis();
        this.d = z;
        this.e = z && z2;
        this.g = null;
        this.f = true;
    }

    public final void b() {
        jb4 jb4Var = this.b;
        if (jb4Var != null) {
            this.b = null;
            Integer valueOf = this.e ? Integer.valueOf((int) (SystemClock.uptimeMillis() - this.c)) : null;
            String str = this.a.b;
            if (jb4Var == gb4.h) {
                gb4.h = null;
            }
            jb4Var.i = valueOf;
            if (str != null) {
                gb4.e.postRunnable(new za4(str, jb4Var, (byte) 0));
            }
        }
    }

    public final void c(boolean z, boolean z2, boolean z3, e eVar) {
        boolean z4 = false;
        boolean z5 = this.b != null && SystemClock.uptimeMillis() - this.c >= 3600000;
        jb4 jb4Var = this.b;
        if (jb4Var != null && (!z || z5)) {
            this.e = true;
        }
        if (jb4Var != null && !z && this.g == null) {
            this.g = eVar;
        }
        e eVar2 = this.g;
        if (eVar2 != null && eVar != eVar2) {
            z4 = true;
        }
        if (jb4Var != null && this.e && (z5 || (!this.d ? !((!z2 || this.f) && !z4) : !z3))) {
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
