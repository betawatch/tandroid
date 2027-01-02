// default package

import android.os.SystemClock;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class jb4 {
    public final ra3 a;
    public db4 b;
    public long c;
    public boolean d;
    public boolean e;
    public boolean f;
    public e g;

    public jb4(cp3 cp3Var, ra3 ra3Var) {
        this.a = ra3Var;
    }

    public final void a(db4 db4Var, boolean z, boolean z2) {
        b();
        this.b = db4Var;
        this.c = SystemClock.uptimeMillis();
        this.d = z;
        this.e = z && z2;
        this.g = null;
        this.f = true;
    }

    public final void b() {
        db4 db4Var = this.b;
        if (db4Var != null) {
            this.b = null;
            Integer valueOf = this.e ? Integer.valueOf((int) (SystemClock.uptimeMillis() - this.c)) : null;
            String str = this.a.b;
            if (db4Var == ab4.i) {
                ab4.i = null;
            }
            db4Var.i = valueOf;
            if (str != null) {
                ab4.e.postRunnable(new va4(str, db4Var, (byte) 0));
            }
        }
    }

    public final void c(boolean z, boolean z2, boolean z3, e eVar) {
        boolean z4 = false;
        boolean z5 = this.b != null && SystemClock.uptimeMillis() - this.c >= 3600000;
        db4 db4Var = this.b;
        if (db4Var != null && (!z || z5)) {
            this.e = true;
        }
        if (db4Var != null && !z && this.g == null) {
            this.g = eVar;
        }
        e eVar2 = this.g;
        if (eVar2 != null && eVar != eVar2) {
            z4 = true;
        }
        if (db4Var != null && this.e && (z5 || (!this.d ? !((!z2 || this.f) && !z4) : !z3))) {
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
