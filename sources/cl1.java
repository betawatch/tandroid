// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class cl1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jl1 b;

    public /* synthetic */ cl1(jl1 jl1Var, byte b) {
        this.a = b;
        this.b = jl1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 1;
        jl1 jl1Var = this.b;
        switch (b) {
            case 0:
                jl1Var.m0(view);
                break;
            case 1:
                jl1Var.w.n(jl1Var.y != null, new zk1(jl1Var, b2), new n1(jl1Var, (byte) 11), 0);
                jl1Var.N.I(0);
                jl1Var.N.L(43);
                jl1Var.h.d();
                break;
            case 2:
                if (!jl1Var.n0) {
                    jl1Var.r0();
                    break;
                } else if (jl1Var.e0) {
                    jl1Var.e0 = false;
                    jl1Var.t0();
                    break;
                }
                break;
            default:
                if (!jl1Var.e0) {
                    jl1Var.e0 = true;
                    jl1Var.t0();
                    break;
                }
                break;
        }
    }
}
