// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class c56 implements fw3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ c56(FrameLayout frameLayout, boolean z, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = z;
    }

    @Override // fw3
    public final void a(sza szaVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                u56 u56Var = (u56) frameLayout;
                k68 k68Var = u56Var.Z0;
                if (szaVar == u56Var.k1) {
                    u56Var.k1 = null;
                    if (!z2) {
                        k68Var.setVisibility(8);
                    }
                    k68Var.setMaskProvider(null);
                    break;
                }
                break;
            case 1:
                u56 u56Var2 = (u56) frameLayout;
                h56 h56Var = u56Var2.l1;
                if (szaVar == u56Var2.r1) {
                    u56Var2.r1 = null;
                    if (!z2) {
                        h56Var.setVisibility(8);
                        fh8.e(u56Var2.u1).g();
                        h56Var.getAdapter().f();
                        break;
                    }
                }
                break;
            default:
                l97 l97Var = (l97) frameLayout;
                if (!z) {
                    l97Var.P = null;
                    l97Var.setVisibility(z2 ? 8 : 0);
                    if (l97Var.S && z2) {
                        l97Var.S = false;
                        l97Var.b.setLayoutManager(l97Var.getNeededLayoutManager());
                        l97Var.N = true;
                        l97Var.o(true);
                        break;
                    }
                }
                break;
        }
    }
}
