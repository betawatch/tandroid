// default package

import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ag5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mg5 b;

    public /* synthetic */ ag5(mg5 mg5Var, byte b) {
        this.a = b;
        this.b = mg5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        mg5 mg5Var = this.b;
        switch (b) {
            case 0:
                mg5Var.Y = null;
                mg5Var.a0.b();
                mg5Var.h.b();
                mg5Var.m0();
                mg5Var.w0();
                mg5Var.x0();
                break;
            case 1:
                mg5Var.f.r.clearFocus();
                mg5Var.f.r.requestFocus();
                ol.F3(mg5Var.f.r);
                break;
            case 2:
                mg5Var.s0();
                break;
            case 3:
                mg5Var.r0(mg5Var.o0());
                break;
            default:
                mg5Var.r0(mg5Var.o0());
                break;
        }
    }
}
