// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class r16 implements pu3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ r16(FrameLayout frameLayout, boolean z, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = z;
    }

    @Override // pu3
    public final void a(ata ataVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                j26 j26Var = (j26) frameLayout;
                a28 a28Var = j26Var.Z0;
                if (ataVar == j26Var.k1) {
                    j26Var.k1 = null;
                    if (!z2) {
                        a28Var.setVisibility(8);
                    }
                    a28Var.setMaskProvider(null);
                    break;
                }
                break;
            case 1:
                j26 j26Var2 = (j26) frameLayout;
                w16 w16Var = j26Var2.l1;
                if (ataVar == j26Var2.r1) {
                    j26Var2.r1 = null;
                    if (!z2) {
                        w16Var.setVisibility(8);
                        jc8.e(j26Var2.u1).g();
                        w16Var.getAdapter().f();
                        break;
                    }
                }
                break;
            default:
                l57 l57Var = (l57) frameLayout;
                if (!z) {
                    l57Var.P = null;
                    l57Var.setVisibility(z2 ? 8 : 0);
                    if (l57Var.S && z2) {
                        l57Var.S = false;
                        l57Var.b.setLayoutManager(l57Var.getNeededLayoutManager());
                        l57Var.N = true;
                        l57Var.o(true);
                        break;
                    }
                }
                break;
        }
    }
}
