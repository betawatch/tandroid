// default package

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class v0a extends kb9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gk3 b;
    public final /* synthetic */ mj3 c;

    public /* synthetic */ v0a(mj3 mj3Var, gk3 gk3Var, byte b) {
        this.a = b;
        this.c = mj3Var;
        this.b = gk3Var;
    }

    @Override // kb9
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        gk3 gk3Var = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    hl.u1(gk3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 1:
                if (i == 1) {
                    hl.u1(gk3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 2:
                if (i == 1) {
                    hl.u1(gk3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                if (i == 1) {
                    hl.u1(gk3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
        }
    }

    @Override // kb9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        oj3 oj3Var;
        int i3;
        ra9 ra9Var;
        byte b = this.a;
        mj3 mj3Var = this.c;
        switch (b) {
            case 0:
                mj3Var.r0.W();
                mj3Var.U();
                break;
            case 1:
                mj3Var.y0.X();
                mj3Var.U();
                break;
            case 2:
                z0a z0aVar = mj3Var.e0;
                e76 e76Var = mj3Var.f0;
                int K0 = e76Var.K0();
                int M0 = e76Var.M0();
                int abs = Math.abs(e76Var.M0() - K0) + 1;
                int b2 = recyclerView.getAdapter().b();
                if (abs > 0 && (((z0aVar.V.a() != 0 && !z0aVar.Y) || !z0aVar.X) && (M0 == b2 - 1 || ((oj3Var = z0aVar.V) != null && oj3Var.a() != 0 && (i3 = z0aVar.Z) >= 0 && K0 <= i3 && M0 >= i3)))) {
                    z0aVar.P();
                }
                mj3Var.U();
                break;
            default:
                b1a b1aVar = mj3Var.m0;
                if (b1aVar.b0 && !b1aVar.Z && !TextUtils.isEmpty(b1aVar.e0) && (ra9Var = b1aVar.d) != null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 < ra9Var.getChildCount()) {
                            if (!(ra9Var.getChildAt(i4) instanceof ul4)) {
                                i4++;
                            } else if (b1aVar.b0 && !b1aVar.Z && !TextUtils.isEmpty(b1aVar.e0)) {
                                b1aVar.W(true);
                            }
                        }
                    }
                }
                mj3Var.U();
                break;
        }
    }
}
