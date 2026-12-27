// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class swb {
    public final int a;
    public int b;
    public boolean c;
    public long d;
    public final /* synthetic */ ic0 e;

    public swb(ic0 ic0Var, int i) {
        this.e = ic0Var;
        this.a = i;
    }

    public final void a() {
        ic0 ic0Var = this.e;
        tzb tzbVar = (tzb) ic0Var.f;
        sd4 sd4Var = (sd4) ic0Var.a;
        int v0 = sd4Var.v0();
        if (!sd4Var.s() || sd4Var.h() == 1 || sd4Var.h() == 4 || v0 == 0 || v0 == 1) {
            if (this.c) {
                tzbVar.i(4);
            }
            this.c = false;
            return;
        }
        ((rzb) ic0Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.c;
        int i = this.a;
        if (z && this.b == v0) {
            if (elapsedRealtime - this.d >= i) {
                ((md4) ic0Var.c).a.w1(new bd4(2, new twb(4, i), 1003));
                return;
            }
            return;
        }
        this.c = true;
        this.d = elapsedRealtime;
        this.b = v0;
        tzbVar.i(4);
        tzbVar.k(4, i);
    }
}
