// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r46 implements pv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ r46(FrameLayout frameLayout, boolean z, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = z;
    }

    @Override // pv3
    public final void a(mza mzaVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                j56 j56Var = (j56) frameLayout;
                l48 l48Var = j56Var.W0;
                if (mzaVar == j56Var.g1) {
                    j56Var.g1 = null;
                    if (!z2) {
                        l48Var.setVisibility(8);
                    }
                    l48Var.setMaskProvider(null);
                    break;
                }
                break;
            case 1:
                j56 j56Var2 = (j56) frameLayout;
                e56 e56Var = j56Var2.h1;
                if (mzaVar == j56Var2.n1) {
                    j56Var2.n1 = null;
                    if (!z2) {
                        e56Var.setVisibility(8);
                        qf8.e(j56Var2.q1).g();
                        e56Var.getAdapter().f();
                        break;
                    }
                }
                break;
            default:
                g87 g87Var = (g87) frameLayout;
                if (!z) {
                    g87Var.M = null;
                    g87Var.setVisibility(z2 ? 8 : 0);
                    if (g87Var.P && z2) {
                        g87Var.P = false;
                        g87Var.b.setLayoutManager(g87Var.getNeededLayoutManager());
                        g87Var.K = true;
                        g87Var.o(true);
                        break;
                    }
                }
                break;
        }
    }
}
