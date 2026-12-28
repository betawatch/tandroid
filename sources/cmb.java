// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class cmb {
    public final int a;
    public int b;
    public boolean c;
    public long d;
    public final /* synthetic */ sb0 e;

    public cmb(sb0 sb0Var, int i) {
        this.e = sb0Var;
        this.a = i;
    }

    public final void a() {
        sb0 sb0Var = this.e;
        cpb cpbVar = (cpb) sb0Var.f;
        ea4 ea4Var = (ea4) sb0Var.a;
        int v0 = ea4Var.v0();
        if (!ea4Var.s() || ea4Var.h() == 1 || ea4Var.h() == 4 || v0 == 0 || v0 == 1) {
            if (this.c) {
                cpbVar.i(4);
            }
            this.c = false;
            return;
        }
        ((apb) sb0Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.c;
        int i = this.a;
        if (z && this.b == v0) {
            if (elapsedRealtime - this.d >= i) {
                ((y94) sb0Var.c).a.w1(new n94(2, new dmb(4, i), 1003));
                return;
            }
            return;
        }
        this.c = true;
        this.d = elapsedRealtime;
        this.b = v0;
        cpbVar.i(4);
        cpbVar.k(4, i);
    }
}
