// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a26 implements ru3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ a26(FrameLayout frameLayout, boolean z, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = z;
    }

    @Override // ru3
    public final void a(mva mvaVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                s26 s26Var = (s26) frameLayout;
                v08 v08Var = s26Var.p1;
                if (mvaVar == s26Var.z1) {
                    s26Var.z1 = null;
                    if (!z2) {
                        v08Var.setVisibility(8);
                    }
                    v08Var.setMaskProvider(null);
                    break;
                }
                break;
            case 1:
                s26 s26Var2 = (s26) frameLayout;
                n26 n26Var = s26Var2.A1;
                if (mvaVar == s26Var2.G1) {
                    s26Var2.G1 = null;
                    if (!z2) {
                        n26Var.setVisibility(8);
                        zb8.e(s26Var2.J1).g();
                        n26Var.getAdapter().f();
                        break;
                    }
                }
                break;
            default:
                y57 y57Var = (y57) frameLayout;
                if (!z) {
                    y57Var.M = null;
                    y57Var.setVisibility(z2 ? 8 : 0);
                    if (y57Var.P && z2) {
                        y57Var.P = false;
                        y57Var.b.setLayoutManager(y57Var.getNeededLayoutManager());
                        y57Var.K = true;
                        y57Var.o(true);
                        break;
                    }
                }
                break;
        }
    }
}
