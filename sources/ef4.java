// default package

import android.os.SystemClock;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ef4 {
    public final kd3 a;
    public xe4 b;
    public long c;
    public boolean d;
    public boolean e;
    public boolean f;
    public e g;

    public ef4(as3 as3Var, kd3 kd3Var) {
        this.a = kd3Var;
    }

    public final void a(xe4 xe4Var, boolean z, boolean z2) {
        b();
        this.b = xe4Var;
        this.c = SystemClock.uptimeMillis();
        this.d = z;
        this.e = z && z2;
        this.g = null;
        this.f = true;
    }

    public final void b() {
        xe4 xe4Var = this.b;
        if (xe4Var != null) {
            this.b = null;
            Integer valueOf = this.e ? Integer.valueOf((int) (SystemClock.uptimeMillis() - this.c)) : null;
            String str = this.a.b;
            if (xe4Var == ue4.i) {
                ue4.i = null;
            }
            xe4Var.i = valueOf;
            if (str != null) {
                ue4.e.postRunnable(new oe4(str, xe4Var, (byte) 0));
            }
        }
    }

    public final void c(boolean z, boolean z2, boolean z3, e eVar) {
        boolean z4 = false;
        boolean z5 = this.b != null && SystemClock.uptimeMillis() - this.c >= 3600000;
        xe4 xe4Var = this.b;
        if (xe4Var != null && (!z || z5)) {
            this.e = true;
        }
        if (xe4Var != null && !z && this.g == null) {
            this.g = eVar;
        }
        e eVar2 = this.g;
        if (eVar2 != null && eVar != eVar2) {
            z4 = true;
        }
        if (xe4Var != null && this.e && (z5 || (!this.d ? !((!z2 || this.f) && !z4) : !z3))) {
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
