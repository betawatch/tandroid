// default package

import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ff5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rf5 b;

    public /* synthetic */ ff5(rf5 rf5Var, byte b) {
        this.a = b;
        this.b = rf5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        rf5 rf5Var = this.b;
        switch (b) {
            case 0:
                rf5Var.Y = null;
                rf5Var.a0.b();
                rf5Var.h.b();
                rf5Var.m0();
                rf5Var.w0();
                rf5Var.x0();
                break;
            case 1:
                rf5Var.f.r.clearFocus();
                rf5Var.f.r.requestFocus();
                gl.F3(rf5Var.f.r);
                break;
            case 2:
                rf5Var.s0();
                break;
            case 3:
                rf5Var.r0(rf5Var.o0());
                break;
            default:
                rf5Var.r0(rf5Var.o0());
                break;
        }
    }
}
