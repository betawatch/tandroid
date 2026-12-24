// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gb6 implements lz3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ gb6(FrameLayout frameLayout, boolean z, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = z;
    }

    @Override // lz3
    public final void a(g9b g9bVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                zb6 zb6Var = (zb6) frameLayout;
                pc8 pc8Var = zb6Var.Z0;
                if (g9bVar == zb6Var.k1) {
                    zb6Var.k1 = null;
                    if (!z2) {
                        pc8Var.setVisibility(8);
                    }
                    pc8Var.setMaskProvider(null);
                    break;
                }
                break;
            case 1:
                zb6 zb6Var2 = (zb6) frameLayout;
                lb6 lb6Var = zb6Var2.l1;
                if (g9bVar == zb6Var2.r1) {
                    zb6Var2.r1 = null;
                    if (!z2) {
                        lb6Var.setVisibility(8);
                        vn8.e(zb6Var2.u1).g();
                        lb6Var.getAdapter().f();
                        break;
                    }
                }
                break;
            default:
                mf7 mf7Var = (mf7) frameLayout;
                if (!z) {
                    mf7Var.P = null;
                    mf7Var.setVisibility(z2 ? 8 : 0);
                    if (mf7Var.S && z2) {
                        mf7Var.S = false;
                        mf7Var.b.setLayoutManager(mf7Var.getNeededLayoutManager());
                        mf7Var.N = true;
                        mf7Var.o(true);
                        break;
                    }
                }
                break;
        }
    }
}
