// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l26 implements tu3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ l26(FrameLayout frameLayout, boolean z, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = z;
    }

    @Override // tu3
    public final void a(axa axaVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                d36 d36Var = (d36) frameLayout;
                d28 d28Var = d36Var.p1;
                if (axaVar == d36Var.z1) {
                    d36Var.z1 = null;
                    if (!z2) {
                        d28Var.setVisibility(8);
                    }
                    d28Var.setMaskProvider(null);
                    break;
                }
                break;
            case 1:
                d36 d36Var2 = (d36) frameLayout;
                y26 y26Var = d36Var2.A1;
                if (axaVar == d36Var2.G1) {
                    d36Var2.G1 = null;
                    if (!z2) {
                        y26Var.setVisibility(8);
                        id8.e(d36Var2.J1).g();
                        y26Var.getAdapter().f();
                        break;
                    }
                }
                break;
            default:
                k67 k67Var = (k67) frameLayout;
                if (!z) {
                    k67Var.M = null;
                    k67Var.setVisibility(z2 ? 8 : 0);
                    if (k67Var.P && z2) {
                        k67Var.P = false;
                        k67Var.b.setLayoutManager(k67Var.getNeededLayoutManager());
                        k67Var.K = true;
                        k67Var.o(true);
                        break;
                    }
                }
                break;
        }
    }
}
