// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class pz5 implements ft3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ pz5(FrameLayout frameLayout, boolean z, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = z;
    }

    @Override // ft3
    public final void a(eoa eoaVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                g06 g06Var = (g06) frameLayout;
                kz7 kz7Var = g06Var.Z0;
                if (eoaVar == g06Var.k1) {
                    g06Var.k1 = null;
                    if (!z2) {
                        kz7Var.setVisibility(8);
                    }
                    kz7Var.setMaskProvider(null);
                    break;
                }
                break;
            case 1:
                g06 g06Var2 = (g06) frameLayout;
                uz5 uz5Var = g06Var2.l1;
                if (eoaVar == g06Var2.r1) {
                    g06Var2.r1 = null;
                    if (!z2) {
                        uz5Var.setVisibility(8);
                        r98.e(g06Var2.u1).g();
                        uz5Var.getAdapter().f();
                        break;
                    }
                }
                break;
            default:
                b37 b37Var = (b37) frameLayout;
                if (!z) {
                    b37Var.P = null;
                    b37Var.setVisibility(z2 ? 8 : 0);
                    if (b37Var.S && z2) {
                        b37Var.S = false;
                        b37Var.b.setLayoutManager(b37Var.getNeededLayoutManager());
                        b37Var.N = true;
                        b37Var.o(true);
                        break;
                    }
                }
                break;
        }
    }
}
