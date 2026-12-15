// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u46 implements qv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ u46(FrameLayout frameLayout, boolean z, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = z;
    }

    @Override // qv3
    public final void a(pza pzaVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                m56 m56Var = (m56) frameLayout;
                o48 o48Var = m56Var.W0;
                if (pzaVar == m56Var.g1) {
                    m56Var.g1 = null;
                    if (!z2) {
                        o48Var.setVisibility(8);
                    }
                    o48Var.setMaskProvider(null);
                    break;
                }
                break;
            case 1:
                m56 m56Var2 = (m56) frameLayout;
                h56 h56Var = m56Var2.h1;
                if (pzaVar == m56Var2.n1) {
                    m56Var2.n1 = null;
                    if (!z2) {
                        h56Var.setVisibility(8);
                        tf8.e(m56Var2.q1).g();
                        h56Var.getAdapter().f();
                        break;
                    }
                }
                break;
            default:
                j87 j87Var = (j87) frameLayout;
                if (!z) {
                    j87Var.M = null;
                    j87Var.setVisibility(z2 ? 8 : 0);
                    if (j87Var.P && z2) {
                        j87Var.P = false;
                        j87Var.b.setLayoutManager(j87Var.getNeededLayoutManager());
                        j87Var.K = true;
                        j87Var.o(true);
                        break;
                    }
                }
                break;
        }
    }
}
