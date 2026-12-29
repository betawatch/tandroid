// default package

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class a7a extends sh9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ an3 b;
    public final /* synthetic */ im3 c;

    public /* synthetic */ a7a(im3 im3Var, an3 an3Var, byte b) {
        this.a = b;
        this.c = im3Var;
        this.b = an3Var;
    }

    @Override // sh9
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        an3 an3Var = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    nm.x1(an3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 1:
                if (i == 1) {
                    nm.x1(an3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 2:
                if (i == 1) {
                    nm.x1(an3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                if (i == 1) {
                    nm.x1(an3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
        }
    }

    @Override // sh9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        el3 el3Var;
        int i3;
        ch9 ch9Var;
        byte b = this.a;
        im3 im3Var = this.c;
        switch (b) {
            case 0:
                im3Var.u0.W();
                im3Var.T();
                break;
            case 1:
                im3Var.B0.X();
                im3Var.T();
                break;
            case 2:
                e7a e7aVar = im3Var.h0;
                xb6 xb6Var = im3Var.i0;
                int K0 = xb6Var.K0();
                int M0 = xb6Var.M0();
                int abs = Math.abs(xb6Var.M0() - K0) + 1;
                int b2 = recyclerView.getAdapter().b();
                if (abs > 0 && (((e7aVar.Y.a() != 0 && !e7aVar.b0) || !e7aVar.a0) && (M0 == b2 - 1 || ((el3Var = e7aVar.Y) != null && el3Var.a() != 0 && (i3 = e7aVar.c0) >= 0 && K0 <= i3 && M0 >= i3)))) {
                    e7aVar.P();
                }
                im3Var.T();
                break;
            default:
                g7a g7aVar = im3Var.p0;
                if (g7aVar.e0 && !g7aVar.c0 && !TextUtils.isEmpty(g7aVar.h0) && (ch9Var = g7aVar.d) != null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 < ch9Var.getChildCount()) {
                            if (!(ch9Var.getChildAt(i4) instanceof lp4)) {
                                i4++;
                            } else if (g7aVar.e0 && !g7aVar.c0 && !TextUtils.isEmpty(g7aVar.h0)) {
                                g7aVar.W(true);
                            }
                        }
                    }
                }
                im3Var.T();
                break;
        }
    }
}
