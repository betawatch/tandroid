// default package

import android.os.SystemClock;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class gd4 {
    public final qc4 a;
    public zc4 b;
    public long c;
    public boolean d;
    public boolean e;
    public boolean f;
    public e g;

    public gd4(xt3 xt3Var, qc4 qc4Var) {
        this.a = qc4Var;
    }

    public final void a(zc4 zc4Var, boolean z, boolean z2) {
        b();
        this.b = zc4Var;
        this.c = SystemClock.uptimeMillis();
        this.d = z;
        this.e = z && z2;
        this.g = null;
        this.f = true;
    }

    public final void b() {
        zc4 zc4Var = this.b;
        if (zc4Var != null) {
            this.b = null;
            Integer valueOf = this.e ? Integer.valueOf((int) (SystemClock.uptimeMillis() - this.c)) : null;
            String str = this.a.b;
            if (zc4Var == wc4.h) {
                wc4.h = null;
            }
            zc4Var.i = valueOf;
            if (str != null) {
                wc4.e.postRunnable(new pc4(str, zc4Var, (byte) 0));
            }
        }
    }

    public final void c(boolean z, boolean z2, boolean z3, e eVar) {
        boolean z4 = false;
        boolean z5 = this.b != null && SystemClock.uptimeMillis() - this.c >= 3600000;
        zc4 zc4Var = this.b;
        if (zc4Var != null && (!z || z5)) {
            this.e = true;
        }
        if (zc4Var != null && !z && this.g == null) {
            this.g = eVar;
        }
        e eVar2 = this.g;
        if (eVar2 != null && eVar != eVar2) {
            z4 = true;
        }
        if (zc4Var != null && this.e && (z5 || (!this.d ? !((!z2 || this.f) && !z4) : !z3))) {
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
