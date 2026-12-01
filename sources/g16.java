// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g16 implements xt3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ g16(FrameLayout frameLayout, boolean z, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = z;
    }

    @Override // xt3
    public final void a(uua uuaVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                y16 y16Var = (y16) frameLayout;
                g08 g08Var = y16Var.l1;
                if (uuaVar == y16Var.v1) {
                    y16Var.v1 = null;
                    if (!z2) {
                        g08Var.setVisibility(8);
                    }
                    g08Var.setMaskProvider(null);
                    break;
                }
                break;
            case 1:
                y16 y16Var2 = (y16) frameLayout;
                t16 t16Var = y16Var2.w1;
                if (uuaVar == y16Var2.C1) {
                    y16Var2.C1 = null;
                    if (!z2) {
                        t16Var.setVisibility(8);
                        kb8.e(y16Var2.F1).g();
                        t16Var.getAdapter().f();
                        break;
                    }
                }
                break;
            default:
                f57 f57Var = (f57) frameLayout;
                if (!z) {
                    f57Var.M = null;
                    f57Var.setVisibility(z2 ? 8 : 0);
                    if (f57Var.P && z2) {
                        f57Var.P = false;
                        f57Var.b.setLayoutManager(f57Var.getNeededLayoutManager());
                        f57Var.K = true;
                        f57Var.o(true);
                        break;
                    }
                }
                break;
        }
    }
}
