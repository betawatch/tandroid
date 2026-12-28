// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b56 implements ew3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ b56(FrameLayout frameLayout, boolean z, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = z;
    }

    @Override // ew3
    public final void a(xxa xxaVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                t56 t56Var = (t56) frameLayout;
                r48 r48Var = t56Var.Z0;
                if (xxaVar == t56Var.k1) {
                    t56Var.k1 = null;
                    if (!z2) {
                        r48Var.setVisibility(8);
                    }
                    r48Var.setMaskProvider(null);
                    break;
                }
                break;
            case 1:
                t56 t56Var2 = (t56) frameLayout;
                g56 g56Var = t56Var2.l1;
                if (xxaVar == t56Var2.r1) {
                    t56Var2.r1 = null;
                    if (!z2) {
                        g56Var.setVisibility(8);
                        nf8.e(t56Var2.u1).g();
                        g56Var.getAdapter().f();
                        break;
                    }
                }
                break;
            default:
                f87 f87Var = (f87) frameLayout;
                if (!z) {
                    f87Var.P = null;
                    f87Var.setVisibility(z2 ? 8 : 0);
                    if (f87Var.S && z2) {
                        f87Var.S = false;
                        f87Var.b.setLayoutManager(f87Var.getNeededLayoutManager());
                        f87Var.N = true;
                        f87Var.o(true);
                        break;
                    }
                }
                break;
        }
    }
}
