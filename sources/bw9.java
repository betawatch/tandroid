// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class bw9 extends y59 {
    public final /* synthetic */ cw9 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bw9(cw9 cw9Var, int i, View view, bqc bqcVar, ave aveVar) {
        super(null, i, view, bqcVar, true, aveVar);
        this.g0 = cw9Var;
    }

    @Override // y59
    public final boolean e() {
        return this.v > 0 || this.t || this.E.k != 1.0f;
    }

    @Override // y59
    public final boolean h() {
        return !e();
    }

    @Override // y59
    public final int i() {
        return 18;
    }

    @Override // y59
    public final void s(float f) {
        int i = this.h;
        cw9 cw9Var = this.g0;
        boolean z = cw9Var.e;
        dw9 dw9Var = cw9Var.s;
        this.M = im2.f(f, i, eve.u0(z ? eve.ok : eve.gb, dw9Var.c));
        int f2 = im2.f(f, this.f, cw9Var.e ? eve.u0(eve.lk, dw9Var.c) : 0);
        this.N = f2;
        this.M = eve.s(f2, this.M);
        this.O = im2.f(f, this.g, cw9Var.e ? 1526726655 : eve.u0(eve.hb, dw9Var.c));
    }
}
