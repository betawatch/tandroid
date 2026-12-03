// default package

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class n2a extends ed9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rl3 b;
    public final /* synthetic */ yk3 c;

    public /* synthetic */ n2a(yk3 yk3Var, rl3 rl3Var, byte b) {
        this.a = b;
        this.c = yk3Var;
        this.b = rl3Var;
    }

    @Override // ed9
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        rl3 rl3Var = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    ol.u1(rl3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 1:
                if (i == 1) {
                    ol.u1(rl3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 2:
                if (i == 1) {
                    ol.u1(rl3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                if (i == 1) {
                    ol.u1(rl3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
        }
    }

    @Override // ed9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        al3 al3Var;
        int i3;
        lc9 lc9Var;
        byte b = this.a;
        yk3 yk3Var = this.c;
        switch (b) {
            case 0:
                yk3Var.r0.W();
                yk3Var.S();
                break;
            case 1:
                yk3Var.y0.X();
                yk3Var.S();
                break;
            case 2:
                r2a r2aVar = yk3Var.e0;
                u86 u86Var = yk3Var.f0;
                int K0 = u86Var.K0();
                int M0 = u86Var.M0();
                int abs = Math.abs(u86Var.M0() - K0) + 1;
                int b2 = recyclerView.getAdapter().b();
                if (abs > 0 && (((r2aVar.V.a() != 0 && !r2aVar.Y) || !r2aVar.X) && (M0 == b2 - 1 || ((al3Var = r2aVar.V) != null && al3Var.a() != 0 && (i3 = r2aVar.Z) >= 0 && K0 <= i3 && M0 >= i3)))) {
                    r2aVar.P();
                }
                yk3Var.S();
                break;
            default:
                t2a t2aVar = yk3Var.m0;
                if (t2aVar.b0 && !t2aVar.Z && !TextUtils.isEmpty(t2aVar.e0) && (lc9Var = t2aVar.d) != null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 < lc9Var.getChildCount()) {
                            if (!(lc9Var.getChildAt(i4) instanceof kn4)) {
                                i4++;
                            } else if (t2aVar.b0 && !t2aVar.Z && !TextUtils.isEmpty(t2aVar.e0)) {
                                t2aVar.W(true);
                            }
                        }
                    }
                }
                yk3Var.S();
                break;
        }
    }
}
