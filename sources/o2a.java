// default package

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class o2a extends fd9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rl3 b;
    public final /* synthetic */ yk3 c;

    public /* synthetic */ o2a(yk3 yk3Var, rl3 rl3Var, byte b) {
        this.a = b;
        this.c = yk3Var;
        this.b = rl3Var;
    }

    @Override // fd9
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

    @Override // fd9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        al3 al3Var;
        int i3;
        mc9 mc9Var;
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
                s2a s2aVar = yk3Var.e0;
                v86 v86Var = yk3Var.f0;
                int K0 = v86Var.K0();
                int M0 = v86Var.M0();
                int abs = Math.abs(v86Var.M0() - K0) + 1;
                int b2 = recyclerView.getAdapter().b();
                if (abs > 0 && (((s2aVar.V.a() != 0 && !s2aVar.Y) || !s2aVar.X) && (M0 == b2 - 1 || ((al3Var = s2aVar.V) != null && al3Var.a() != 0 && (i3 = s2aVar.Z) >= 0 && K0 <= i3 && M0 >= i3)))) {
                    s2aVar.P();
                }
                yk3Var.S();
                break;
            default:
                u2a u2aVar = yk3Var.m0;
                if (u2aVar.b0 && !u2aVar.Z && !TextUtils.isEmpty(u2aVar.e0) && (mc9Var = u2aVar.d) != null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 < mc9Var.getChildCount()) {
                            if (!(mc9Var.getChildAt(i4) instanceof ln4)) {
                                i4++;
                            } else if (u2aVar.b0 && !u2aVar.Z && !TextUtils.isEmpty(u2aVar.e0)) {
                                u2aVar.W(true);
                            }
                        }
                    }
                }
                yk3Var.S();
                break;
        }
    }
}
