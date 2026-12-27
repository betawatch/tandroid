// default package

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class aea extends go9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yp3 b;
    public final /* synthetic */ fp3 c;

    public /* synthetic */ aea(fp3 fp3Var, yp3 yp3Var, byte b) {
        this.a = b;
        this.c = fp3Var;
        this.b = yp3Var;
    }

    @Override // go9
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        yp3 yp3Var = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    an.x1(yp3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 1:
                if (i == 1) {
                    an.x1(yp3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 2:
                if (i == 1) {
                    an.x1(yp3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                if (i == 1) {
                    an.x1(yp3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
        }
    }

    @Override // go9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        hp3 hp3Var;
        int i3;
        pn9 pn9Var;
        byte b = this.a;
        fp3 fp3Var = this.c;
        switch (b) {
            case 0:
                fp3Var.u0.W();
                fp3Var.T();
                break;
            case 1:
                fp3Var.B0.X();
                fp3Var.T();
                break;
            case 2:
                eea eeaVar = fp3Var.h0;
                vh6 vh6Var = fp3Var.i0;
                int K0 = vh6Var.K0();
                int M0 = vh6Var.M0();
                int abs = Math.abs(vh6Var.M0() - K0) + 1;
                int b2 = recyclerView.getAdapter().b();
                if (abs > 0 && (((eeaVar.Y.a() != 0 && !eeaVar.b0) || !eeaVar.a0) && (M0 == b2 - 1 || ((hp3Var = eeaVar.Y) != null && hp3Var.a() != 0 && (i3 = eeaVar.c0) >= 0 && K0 <= i3 && M0 >= i3)))) {
                    eeaVar.P();
                }
                fp3Var.T();
                break;
            default:
                gea geaVar = fp3Var.p0;
                if (geaVar.e0 && !geaVar.c0 && !TextUtils.isEmpty(geaVar.h0) && (pn9Var = geaVar.d) != null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 < pn9Var.getChildCount()) {
                            if (!(pn9Var.getChildAt(i4) instanceof ht4)) {
                                i4++;
                            } else if (geaVar.e0 && !geaVar.c0 && !TextUtils.isEmpty(geaVar.h0)) {
                                geaVar.W(true);
                            }
                        }
                    }
                }
                fp3Var.T();
                break;
        }
    }
}
