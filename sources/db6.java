// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class db6 implements jz3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ db6(FrameLayout frameLayout, boolean z, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = z;
    }

    @Override // jz3
    public final void a(h8b h8bVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                wb6 wb6Var = (wb6) frameLayout;
                qb8 qb8Var = wb6Var.Z0;
                if (h8bVar == wb6Var.k1) {
                    wb6Var.k1 = null;
                    if (!z2) {
                        qb8Var.setVisibility(8);
                    }
                    qb8Var.setMaskProvider(null);
                    break;
                }
                break;
            case 1:
                wb6 wb6Var2 = (wb6) frameLayout;
                ib6 ib6Var = wb6Var2.l1;
                if (h8bVar == wb6Var2.r1) {
                    wb6Var2.r1 = null;
                    if (!z2) {
                        ib6Var.setVisibility(8);
                        vm8.e(wb6Var2.u1).g();
                        ib6Var.getAdapter().f();
                        break;
                    }
                }
                break;
            default:
                xe7 xe7Var = (xe7) frameLayout;
                if (!z) {
                    xe7Var.P = null;
                    xe7Var.setVisibility(z2 ? 8 : 0);
                    if (xe7Var.S && z2) {
                        xe7Var.S = false;
                        xe7Var.b.setLayoutManager(xe7Var.getNeededLayoutManager());
                        xe7Var.N = true;
                        xe7Var.o(true);
                        break;
                    }
                }
                break;
        }
    }
}
