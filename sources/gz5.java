// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gz5 implements zs3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ gz5(FrameLayout frameLayout, boolean z, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = z;
    }

    @Override // zs3
    public final void a(hsa hsaVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                yz5 yz5Var = (yz5) frameLayout;
                ux7 ux7Var = yz5Var.f1;
                if (hsaVar == yz5Var.p1) {
                    yz5Var.p1 = null;
                    if (!z2) {
                        ux7Var.setVisibility(8);
                    }
                    ux7Var.setMaskProvider(null);
                    break;
                }
                break;
            case 1:
                yz5 yz5Var2 = (yz5) frameLayout;
                tz5 tz5Var = yz5Var2.q1;
                if (hsaVar == yz5Var2.w1) {
                    yz5Var2.w1 = null;
                    if (!z2) {
                        tz5Var.setVisibility(8);
                        y88.e(yz5Var2.z1).g();
                        tz5Var.getAdapter().f();
                        break;
                    }
                }
                break;
            default:
                f37 f37Var = (f37) frameLayout;
                if (!z) {
                    f37Var.M = null;
                    f37Var.setVisibility(z2 ? 8 : 0);
                    if (f37Var.P && z2) {
                        f37Var.P = false;
                        f37Var.b.setLayoutManager(f37Var.getNeededLayoutManager());
                        f37Var.K = true;
                        f37Var.o(true);
                        break;
                    }
                }
                break;
        }
    }
}
