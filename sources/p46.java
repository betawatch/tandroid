// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p46 implements nv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ p46(FrameLayout frameLayout, boolean z, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = z;
    }

    @Override // nv3
    public final void a(jza jzaVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                h56 h56Var = (h56) frameLayout;
                h48 h48Var = h56Var.W0;
                if (jzaVar == h56Var.g1) {
                    h56Var.g1 = null;
                    if (!z2) {
                        h48Var.setVisibility(8);
                    }
                    h48Var.setMaskProvider(null);
                    break;
                }
                break;
            case 1:
                h56 h56Var2 = (h56) frameLayout;
                c56 c56Var = h56Var2.h1;
                if (jzaVar == h56Var2.n1) {
                    h56Var2.n1 = null;
                    if (!z2) {
                        c56Var.setVisibility(8);
                        nf8.e(h56Var2.q1).g();
                        c56Var.getAdapter().f();
                        break;
                    }
                }
                break;
            default:
                d87 d87Var = (d87) frameLayout;
                if (!z) {
                    d87Var.M = null;
                    d87Var.setVisibility(z2 ? 8 : 0);
                    if (d87Var.P && z2) {
                        d87Var.P = false;
                        d87Var.b.setLayoutManager(d87Var.getNeededLayoutManager());
                        d87Var.K = true;
                        d87Var.o(true);
                        break;
                    }
                }
                break;
        }
    }
}
