// default package

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class hea extends lo9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eq3 b;
    public final /* synthetic */ lp3 c;

    public /* synthetic */ hea(lp3 lp3Var, eq3 eq3Var, byte b) {
        this.a = b;
        this.c = lp3Var;
        this.b = eq3Var;
    }

    @Override // lo9
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        eq3 eq3Var = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    cn.x1(eq3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 1:
                if (i == 1) {
                    cn.x1(eq3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 2:
                if (i == 1) {
                    cn.x1(eq3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                if (i == 1) {
                    cn.x1(eq3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
        }
    }

    @Override // lo9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        np3 np3Var;
        int i3;
        un9 un9Var;
        byte b = this.a;
        lp3 lp3Var = this.c;
        switch (b) {
            case 0:
                lp3Var.u0.W();
                lp3Var.T();
                break;
            case 1:
                lp3Var.B0.X();
                lp3Var.T();
                break;
            case 2:
                lea leaVar = lp3Var.h0;
                bi6 bi6Var = lp3Var.i0;
                int K0 = bi6Var.K0();
                int M0 = bi6Var.M0();
                int abs = Math.abs(bi6Var.M0() - K0) + 1;
                int b2 = recyclerView.getAdapter().b();
                if (abs > 0 && (((leaVar.Y.a() != 0 && !leaVar.b0) || !leaVar.a0) && (M0 == b2 - 1 || ((np3Var = leaVar.Y) != null && np3Var.a() != 0 && (i3 = leaVar.c0) >= 0 && K0 <= i3 && M0 >= i3)))) {
                    leaVar.P();
                }
                lp3Var.T();
                break;
            default:
                nea neaVar = lp3Var.p0;
                if (neaVar.e0 && !neaVar.c0 && !TextUtils.isEmpty(neaVar.h0) && (un9Var = neaVar.d) != null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 < un9Var.getChildCount()) {
                            if (!(un9Var.getChildAt(i4) instanceof nt4)) {
                                i4++;
                            } else if (neaVar.e0 && !neaVar.c0 && !TextUtils.isEmpty(neaVar.h0)) {
                                neaVar.W(true);
                            }
                        }
                    }
                }
                lp3Var.T();
                break;
        }
    }
}
