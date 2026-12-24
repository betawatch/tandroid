// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ro5 implements pz4, we, x78 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ep5 b;

    public /* synthetic */ ro5(ep5 ep5Var, byte b) {
        this.a = b;
        this.b = ep5Var;
    }

    @Override // x78
    public final rqd A1(View view, rqd rqdVar) {
        int i = cn.J0(rqdVar, false).d;
        ep5 ep5Var = this.b;
        ep5Var.q0 = i;
        fb1 fb1Var = ep5Var.J;
        if (fb1Var != null) {
            fb1Var.setPadding(0, 0, 0, i);
        }
        ep5Var.s0();
        ep5Var.q0();
        return rqd.b;
    }

    @Override // pz4
    public final void a(int i) {
        this.b.b.a(Math.min(i, r1.g0));
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        ep5 ep5Var = this.b;
        switch (b) {
            case 1:
                ep5Var.A0();
                break;
            default:
                ep5Var.finishFragment();
                break;
        }
    }
}
