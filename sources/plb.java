// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class plb {
    public final int a;
    public int b;
    public boolean c;
    public long d;
    public final /* synthetic */ ta0 e;

    public plb(ta0 ta0Var, int i) {
        this.e = ta0Var;
        this.a = i;
    }

    public final void a() {
        ta0 ta0Var = this.e;
        oob oobVar = (oob) ta0Var.f;
        x84 x84Var = (x84) ta0Var.a;
        int v0 = x84Var.v0();
        if (!x84Var.s() || x84Var.h() == 1 || x84Var.h() == 4 || v0 == 0 || v0 == 1) {
            if (this.c) {
                oobVar.g(4);
            }
            this.c = false;
            return;
        }
        ((mob) ta0Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.c;
        int i = this.a;
        if (z && this.b == v0) {
            if (elapsedRealtime - this.d >= i) {
                ((s84) ta0Var.c).a.t1(new j84(2, new qlb(4, i), 1003));
                return;
            }
            return;
        }
        this.c = true;
        this.d = elapsedRealtime;
        this.b = v0;
        oobVar.g(4);
        oobVar.a.sendEmptyMessageDelayed(4, i);
    }
}
