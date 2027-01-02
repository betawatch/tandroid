// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class uxa extends cya {
    public final /* synthetic */ boolean q0;
    public final /* synthetic */ int r0;
    public final /* synthetic */ fya s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uxa(fya fyaVar, Context context, ave aveVar, boolean z, int i) {
        super(context, aveVar);
        this.s0 = fyaVar;
        this.q0 = z;
        this.r0 = i;
    }

    @Override // cya
    public final void e(int i) {
        long j = i;
        fya fyaVar = this.s0;
        fyaVar.E0(j);
        e61 e61Var = fyaVar.v1;
        if (e61Var != null) {
            e61Var.i(oxa.h1(false, md6.a0(null, null, 2131744461, md6.E(j, ',')), fyaVar.L1), true, true);
        }
        if (this.q0) {
            wa6 wa6Var = fyaVar.z1;
            wa6Var.g = j;
            fyaVar.A1.set(wa6Var);
            int i2 = this.r0;
            f(czh.b(i2, i, 3), czh.b(i2, i, 4), true);
        }
    }

    @Override // cya
    public final void setValue(int i) {
        super.setValue(i);
        if (this.q0) {
            int i2 = this.r0;
            f(czh.b(i2, i, 3), czh.b(i2, i, 4), true);
        }
    }
}
