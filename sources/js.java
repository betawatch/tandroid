// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class js extends sf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ js(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // sf9
    public final void d(Rect rect, View view, RecyclerView recyclerView, fg9 fg9Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ns nsVar = (ns) obj;
                int b2 = recyclerView.U(view).b();
                if (b2 == 0) {
                    rect.left = bm.M(18.0f);
                }
                if (b2 != nsVar.getAdapter().b() - 1) {
                    int b3 = nsVar.getAdapter().b();
                    if (b3 != 4) {
                        rect.right = bm.M(24.0f);
                        break;
                    } else {
                        rect.right = ((nsVar.getWidth() - bm.M(36.0f)) - (bm.M(58.0f) * b3)) / (b3 - 1);
                        break;
                    }
                } else {
                    rect.right = bm.M(18.0f);
                    break;
                }
            case 1:
                if (RecyclerView.S(view) == ((ArrayList) obj).size() - 1) {
                    rect.bottom = bm.M(4.0f);
                    break;
                }
                break;
            case 2:
                lp3 lp3Var = (lp3) obj;
                if (lp3Var.G0 > 0.0f && RecyclerView.S(view) == 0) {
                    rect.bottom += (int) lp3Var.G0;
                    break;
                }
                break;
            case 3:
                rect.right = ((vy3) obj).e.C1(RecyclerView.S(view)) ? 0 : bm.M(4.0f);
                rect.bottom = bm.M(4.0f);
                break;
            case 4:
                boolean z = view instanceof x04;
                ex exVar = ((y04) obj).m1;
                if (!z) {
                    exVar.getClass();
                    if (RecyclerView.S(view) == 1) {
                        rect.top = bm.M(14.0f);
                        break;
                    }
                } else {
                    rect.left = -exVar.getPaddingLeft();
                    rect.right = -exVar.getPaddingRight();
                    break;
                }
                break;
            case 5:
                a54 a54Var = (a54) obj;
                n34 n34Var = a54Var.Q;
                if (!(view instanceof fcb)) {
                    if (!(view instanceof hf9) && !(view instanceof s34)) {
                        if (view instanceof lf0) {
                            rect.bottom = bm.M(12.0f);
                            break;
                        }
                    } else {
                        rect.left = -n34Var.getPaddingLeft();
                        rect.right = -n34Var.getPaddingRight();
                        if (view instanceof s34) {
                            rect.top = bm.M(8.0f);
                            break;
                        }
                    }
                } else {
                    rect.left = bm.M(5.0f);
                    rect.right = bm.M(5.0f);
                    if (RecyclerView.S(view) + 1 > a54Var.S.F && !njc.h(a54Var.d1).p() && !a54Var.V0) {
                        rect.top = bm.M(10.0f);
                        break;
                    }
                }
                break;
            case 6:
                if (RecyclerView.S(view) == ((zb7) obj).c.size() - 1) {
                    rect.bottom = bm.M(4.0f);
                    break;
                }
                break;
            case 7:
                super.d(rect, view, recyclerView, fg9Var);
                po7 po7Var = (po7) obj;
                if (RecyclerView.S(view) == po7Var.T1.size()) {
                    rect.bottom = po7Var.c2;
                    break;
                }
                break;
            case 8:
                int S = RecyclerView.S(view);
                ub8 ub8Var = (ub8) obj;
                int i = ub8Var.c0;
                if (S >= i) {
                    int i2 = ub8Var.g0;
                    if (S < i + i2) {
                        int i3 = S - i;
                        int i4 = i3 / 3;
                        boolean z2 = i4 == 0;
                        boolean z3 = i4 == (i2 - 1) / 3;
                        int i5 = i3 % 3;
                        boolean z4 = i5 == 0;
                        boolean z5 = i5 == 2;
                        rect.top = z2 ? bm.M(8.0f) : 0;
                        rect.bottom = z3 ? bm.M(8.0f) : 0;
                        rect.left = z4 ? bm.M(10.0f) : 0;
                        rect.right = z5 ? bm.M(10.0f) : 0;
                        break;
                    }
                }
                break;
            case 9:
                super.d(rect, view, recyclerView, fg9Var);
                raa raaVar = (raa) obj;
                if (RecyclerView.S(view) == raaVar.U1.size()) {
                    rect.bottom = raaVar.g2;
                    break;
                }
                break;
            default:
                super.d(rect, view, recyclerView, fg9Var);
                ikc ikcVar = (ikc) obj;
                if (RecyclerView.S(view) == ikcVar.W1.size()) {
                    rect.bottom = ikcVar.g2;
                    break;
                }
                break;
        }
    }
}
