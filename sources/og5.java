// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class og5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ah5 b;

    public /* synthetic */ og5(ah5 ah5Var, byte b) {
        this.a = b;
        this.b = ah5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ah5 ah5Var = this.b;
        switch (b) {
            case 0:
                ah5Var.Y = null;
                ah5Var.a0.b();
                ah5Var.h.b();
                ah5Var.m0();
                ah5Var.w0();
                ah5Var.x0();
                break;
            case 1:
                ah5Var.f.r.clearFocus();
                ah5Var.f.r.requestFocus();
                ul.G3(ah5Var.f.r);
                break;
            case 2:
                ah5Var.s0();
                break;
            case 3:
                ah5Var.r0(ah5Var.o0());
                break;
            default:
                ah5Var.r0(ah5Var.o0());
                break;
        }
    }
}
