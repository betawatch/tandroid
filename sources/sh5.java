// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sh5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ei5 b;

    public /* synthetic */ sh5(ei5 ei5Var, byte b) {
        this.a = b;
        this.b = ei5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ei5 ei5Var = this.b;
        switch (b) {
            case 0:
                ei5Var.Y = null;
                ei5Var.a0.b();
                ei5Var.h.b();
                ei5Var.m0();
                ei5Var.w0();
                ei5Var.x0();
                break;
            case 1:
                ei5Var.f.r.clearFocus();
                ei5Var.f.r.requestFocus();
                bm.H3(ei5Var.f.r);
                break;
            case 2:
                ei5Var.s0();
                break;
            case 3:
                ei5Var.r0(ei5Var.o0());
                break;
            default:
                ei5Var.r0(ei5Var.o0());
                break;
        }
    }
}
