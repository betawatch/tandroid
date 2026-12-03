// default package

import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bg5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ng5 b;

    public /* synthetic */ bg5(ng5 ng5Var, byte b) {
        this.a = b;
        this.b = ng5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ng5 ng5Var = this.b;
        switch (b) {
            case 0:
                ng5Var.Y = null;
                ng5Var.a0.b();
                ng5Var.h.b();
                ng5Var.m0();
                ng5Var.w0();
                ng5Var.x0();
                break;
            case 1:
                ng5Var.f.r.clearFocus();
                ng5Var.f.r.requestFocus();
                pl.G3(ng5Var.f.r);
                break;
            case 2:
                ng5Var.s0();
                break;
            case 3:
                ng5Var.r0(ng5Var.o0());
                break;
            default:
                ng5Var.r0(ng5Var.o0());
                break;
        }
    }
}
