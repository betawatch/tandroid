// default package

import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ig5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ug5 b;

    public /* synthetic */ ig5(ug5 ug5Var, byte b) {
        this.a = b;
        this.b = ug5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ug5 ug5Var = this.b;
        switch (b) {
            case 0:
                ug5Var.Y = null;
                ug5Var.a0.b();
                ug5Var.h.b();
                ug5Var.m0();
                ug5Var.w0();
                ug5Var.x0();
                break;
            case 1:
                ug5Var.f.r.clearFocus();
                ug5Var.f.r.requestFocus();
                pl.G3(ug5Var.f.r);
                break;
            case 2:
                ug5Var.s0();
                break;
            case 3:
                ug5Var.r0(ug5Var.o0());
                break;
            default:
                ug5Var.r0(ug5Var.o0());
                break;
        }
    }
}
