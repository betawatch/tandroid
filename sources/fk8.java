// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fk8 implements x78, we {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dl8 b;

    public /* synthetic */ fk8(dl8 dl8Var, byte b) {
        this.a = b;
        this.b = dl8Var;
    }

    @Override // x78
    public final rqd A1(View view, rqd rqdVar) {
        b36 J0 = cn.J0(rqdVar, false);
        dl8 dl8Var = this.b;
        dl8Var.f0 = J0;
        nk8 nk8Var = dl8Var.h.b;
        int i = J0.a;
        int paddingTop = nk8Var.getPaddingTop();
        b36 b36Var = dl8Var.f0;
        nk8Var.setPadding(i, paddingTop, b36Var.c, cn.M(72.0f) + b36Var.d);
        nk8 nk8Var2 = dl8Var.n.b;
        int i2 = dl8Var.f0.a;
        int paddingTop2 = nk8Var2.getPaddingTop();
        b36 b36Var2 = dl8Var.f0;
        nk8Var2.setPadding(i2, paddingTop2, b36Var2.c, cn.M(72.0f) + b36Var2.d);
        FrameLayout frameLayout = dl8Var.T;
        b36 b36Var3 = dl8Var.f0;
        frameLayout.setPadding(b36Var3.a, 0, b36Var3.c, b36Var3.d);
        return rqd.b;
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        dl8 dl8Var = this.b;
        switch (b) {
            case 1:
                dl8Var.finishFragment();
                break;
            default:
                dl8Var.J0();
                break;
        }
    }
}
