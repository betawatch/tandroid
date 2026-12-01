// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h16 implements yt3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ h16(FrameLayout frameLayout, boolean z, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = z;
    }

    @Override // yt3
    public final void a(tua tuaVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                z16 z16Var = (z16) frameLayout;
                f08 f08Var = z16Var.l1;
                if (tuaVar == z16Var.v1) {
                    z16Var.v1 = null;
                    if (!z2) {
                        f08Var.setVisibility(8);
                    }
                    f08Var.setMaskProvider(null);
                    break;
                }
                break;
            case 1:
                z16 z16Var2 = (z16) frameLayout;
                u16 u16Var = z16Var2.w1;
                if (tuaVar == z16Var2.C1) {
                    z16Var2.C1 = null;
                    if (!z2) {
                        u16Var.setVisibility(8);
                        jb8.e(z16Var2.F1).g();
                        u16Var.getAdapter().f();
                        break;
                    }
                }
                break;
            default:
                g57 g57Var = (g57) frameLayout;
                if (!z) {
                    g57Var.M = null;
                    g57Var.setVisibility(z2 ? 8 : 0);
                    if (g57Var.P && z2) {
                        g57Var.P = false;
                        g57Var.b.setLayoutManager(g57Var.getNeededLayoutManager());
                        g57Var.K = true;
                        g57Var.o(true);
                        break;
                    }
                }
                break;
        }
    }
}
