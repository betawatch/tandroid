// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class he5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ te5 b;

    public /* synthetic */ he5(te5 te5Var, byte b) {
        this.a = b;
        this.b = te5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        te5 te5Var = this.b;
        switch (b) {
            case 0:
                te5Var.Y = null;
                te5Var.a0.b();
                te5Var.h.b();
                te5Var.l0();
                te5Var.v0();
                te5Var.w0();
                break;
            case 1:
                te5Var.f.r.clearFocus();
                te5Var.f.r.requestFocus();
                hl.F3(te5Var.f.r);
                break;
            case 2:
                te5Var.r0();
                break;
            case 3:
                te5Var.q0(te5Var.n0());
                break;
            default:
                te5Var.q0(te5Var.n0());
                break;
        }
    }
}
