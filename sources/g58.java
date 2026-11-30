// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g58 implements it7, ed {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g68 b;

    public /* synthetic */ g58(g68 g68Var, byte b) {
        this.a = b;
        this.b = g68Var;
    }

    @Override // it7
    public final i5d S(View view, i5d i5dVar) {
        lr5 I0 = gl.I0(i5dVar, false);
        g68 g68Var = this.b;
        g68Var.c0 = I0;
        p58 p58Var = g68Var.h.b;
        int i = I0.a;
        int paddingTop = p58Var.getPaddingTop();
        lr5 lr5Var = g68Var.c0;
        p58Var.setPadding(i, paddingTop, lr5Var.c, gl.M(72.0f) + lr5Var.d);
        p58 p58Var2 = g68Var.n.b;
        int i2 = g68Var.c0.a;
        int paddingTop2 = p58Var2.getPaddingTop();
        lr5 lr5Var2 = g68Var.c0;
        p58Var2.setPadding(i2, paddingTop2, lr5Var2.c, gl.M(72.0f) + lr5Var2.d);
        FrameLayout frameLayout = g68Var.Q;
        lr5 lr5Var3 = g68Var.c0;
        frameLayout.setPadding(lr5Var3.a, 0, lr5Var3.c, lr5Var3.d);
        return i5d.b;
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        g68 g68Var = this.b;
        switch (b) {
            case 1:
                g68Var.finishFragment();
                break;
            default:
                g68Var.A0();
                break;
        }
    }
}
