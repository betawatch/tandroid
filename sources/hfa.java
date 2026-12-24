// default package

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class hfa extends lp9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gq3 b;
    public final /* synthetic */ np3 c;

    public /* synthetic */ hfa(np3 np3Var, gq3 gq3Var, byte b) {
        this.a = b;
        this.c = np3Var;
        this.b = gq3Var;
    }

    @Override // lp9
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        gq3 gq3Var = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    cn.x1(gq3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 1:
                if (i == 1) {
                    cn.x1(gq3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 2:
                if (i == 1) {
                    cn.x1(gq3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                if (i == 1) {
                    cn.x1(gq3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
        }
    }

    @Override // lp9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        pp3 pp3Var;
        int i3;
        uo9 uo9Var;
        byte b = this.a;
        np3 np3Var = this.c;
        switch (b) {
            case 0:
                np3Var.u0.W();
                np3Var.T();
                break;
            case 1:
                np3Var.B0.X();
                np3Var.T();
                break;
            case 2:
                lfa lfaVar = np3Var.h0;
                di6 di6Var = np3Var.i0;
                int K0 = di6Var.K0();
                int M0 = di6Var.M0();
                int abs = Math.abs(di6Var.M0() - K0) + 1;
                int b2 = recyclerView.getAdapter().b();
                if (abs > 0 && (((lfaVar.Y.a() != 0 && !lfaVar.b0) || !lfaVar.a0) && (M0 == b2 - 1 || ((pp3Var = lfaVar.Y) != null && pp3Var.a() != 0 && (i3 = lfaVar.c0) >= 0 && K0 <= i3 && M0 >= i3)))) {
                    lfaVar.P();
                }
                np3Var.T();
                break;
            default:
                nfa nfaVar = np3Var.p0;
                if (nfaVar.e0 && !nfaVar.c0 && !TextUtils.isEmpty(nfaVar.h0) && (uo9Var = nfaVar.d) != null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 < uo9Var.getChildCount()) {
                            if (!(uo9Var.getChildAt(i4) instanceof pt4)) {
                                i4++;
                            } else if (nfaVar.e0 && !nfaVar.c0 && !TextUtils.isEmpty(nfaVar.h0)) {
                                nfaVar.W(true);
                            }
                        }
                    }
                }
                np3Var.T();
                break;
        }
    }
}
