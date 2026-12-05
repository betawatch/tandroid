// default package

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class v3a extends ke9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rl3 b;
    public final /* synthetic */ yk3 c;

    public /* synthetic */ v3a(yk3 yk3Var, rl3 rl3Var, byte b) {
        this.a = b;
        this.c = yk3Var;
        this.b = rl3Var;
    }

    @Override // ke9
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        rl3 rl3Var = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    pl.v1(rl3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 1:
                if (i == 1) {
                    pl.v1(rl3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 2:
                if (i == 1) {
                    pl.v1(rl3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                if (i == 1) {
                    pl.v1(rl3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
        }
    }

    @Override // ke9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        al3 al3Var;
        int i3;
        td9 td9Var;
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
                z3a z3aVar = yk3Var.e0;
                g96 g96Var = yk3Var.f0;
                int K0 = g96Var.K0();
                int M0 = g96Var.M0();
                int abs = Math.abs(g96Var.M0() - K0) + 1;
                int b2 = recyclerView.getAdapter().b();
                if (abs > 0 && (((z3aVar.V.a() != 0 && !z3aVar.Y) || !z3aVar.X) && (M0 == b2 - 1 || ((al3Var = z3aVar.V) != null && al3Var.a() != 0 && (i3 = z3aVar.Z) >= 0 && K0 <= i3 && M0 >= i3)))) {
                    z3aVar.P();
                }
                yk3Var.S();
                break;
            default:
                b4a b4aVar = yk3Var.m0;
                if (b4aVar.b0 && !b4aVar.Z && !TextUtils.isEmpty(b4aVar.e0) && (td9Var = b4aVar.d) != null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 < td9Var.getChildCount()) {
                            if (!(td9Var.getChildAt(i4) instanceof vn4)) {
                                i4++;
                            } else if (b4aVar.b0 && !b4aVar.Z && !TextUtils.isEmpty(b4aVar.e0)) {
                                b4aVar.W(true);
                            }
                        }
                    }
                }
                yk3Var.S();
                break;
        }
    }
}
