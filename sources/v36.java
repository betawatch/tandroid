// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v36 implements bv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ v36(FrameLayout frameLayout, boolean z, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = z;
    }

    @Override // bv3
    public final void a(fya fyaVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                o46 o46Var = (o46) frameLayout;
                q38 q38Var = o46Var.V0;
                if (fyaVar == o46Var.f1) {
                    o46Var.f1 = null;
                    if (!z2) {
                        q38Var.setVisibility(8);
                    }
                    q38Var.setMaskProvider(null);
                    break;
                }
                break;
            case 1:
                o46 o46Var2 = (o46) frameLayout;
                j46 j46Var = o46Var2.g1;
                if (fyaVar == o46Var2.m1) {
                    o46Var2.m1 = null;
                    if (!z2) {
                        j46Var.setVisibility(8);
                        ue8.e(o46Var2.p1).g();
                        j46Var.getAdapter().f();
                        break;
                    }
                }
                break;
            default:
                u77 u77Var = (u77) frameLayout;
                if (!z) {
                    u77Var.M = null;
                    u77Var.setVisibility(z2 ? 8 : 0);
                    if (u77Var.P && z2) {
                        u77Var.P = false;
                        u77Var.b.setLayoutManager(u77Var.getNeededLayoutManager());
                        u77Var.K = true;
                        u77Var.o(true);
                        break;
                    }
                }
                break;
        }
    }
}
