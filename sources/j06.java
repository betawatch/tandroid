// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j06 implements dt3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ j06(FrameLayout frameLayout, boolean z, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = z;
    }

    @Override // dt3
    public final void a(pta ptaVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                b16 b16Var = (b16) frameLayout;
                bz7 bz7Var = b16Var.l1;
                if (ptaVar == b16Var.v1) {
                    b16Var.v1 = null;
                    if (!z2) {
                        bz7Var.setVisibility(8);
                    }
                    bz7Var.setMaskProvider(null);
                    break;
                }
                break;
            case 1:
                b16 b16Var2 = (b16) frameLayout;
                w06 w06Var = b16Var2.w1;
                if (ptaVar == b16Var2.C1) {
                    b16Var2.C1 = null;
                    if (!z2) {
                        w06Var.setVisibility(8);
                        fa8.e(b16Var2.F1).g();
                        w06Var.getAdapter().f();
                        break;
                    }
                }
                break;
            default:
                h47 h47Var = (h47) frameLayout;
                if (!z) {
                    h47Var.M = null;
                    h47Var.setVisibility(z2 ? 8 : 0);
                    if (h47Var.P && z2) {
                        h47Var.P = false;
                        h47Var.b.setLayoutManager(h47Var.getNeededLayoutManager());
                        h47Var.K = true;
                        h47Var.o(true);
                        break;
                    }
                }
                break;
        }
    }
}
