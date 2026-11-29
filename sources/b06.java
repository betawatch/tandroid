// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b06 implements yt3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ b06(FrameLayout frameLayout, boolean z, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = z;
    }

    @Override // yt3
    public final void a(qsa qsaVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                t06 t06Var = (t06) frameLayout;
                fy7 fy7Var = t06Var.l1;
                if (qsaVar == t06Var.v1) {
                    t06Var.v1 = null;
                    if (!z2) {
                        fy7Var.setVisibility(8);
                    }
                    fy7Var.setMaskProvider(null);
                    break;
                }
                break;
            case 1:
                t06 t06Var2 = (t06) frameLayout;
                o06 o06Var = t06Var2.w1;
                if (qsaVar == t06Var2.C1) {
                    t06Var2.C1 = null;
                    if (!z2) {
                        o06Var.setVisibility(8);
                        j98.e(t06Var2.F1).g();
                        o06Var.getAdapter().f();
                        break;
                    }
                }
                break;
            default:
                z37 z37Var = (z37) frameLayout;
                if (!z) {
                    z37Var.M = null;
                    z37Var.setVisibility(z2 ? 8 : 0);
                    if (z37Var.P && z2) {
                        z37Var.P = false;
                        z37Var.b.setLayoutManager(z37Var.getNeededLayoutManager());
                        z37Var.K = true;
                        z37Var.o(true);
                        break;
                    }
                }
                break;
        }
    }
}
