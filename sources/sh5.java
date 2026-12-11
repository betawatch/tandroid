// default package

import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
                ei5Var.n0();
                ei5Var.x0();
                ei5Var.y0();
                break;
            case 1:
                ei5Var.f.r.clearFocus();
                ei5Var.f.r.requestFocus();
                am.H3(ei5Var.f.r);
                break;
            case 2:
                ei5Var.t0();
                break;
            case 3:
                ei5Var.s0(ei5Var.p0());
                break;
            default:
                ei5Var.s0(ei5Var.p0());
                break;
        }
    }
}
