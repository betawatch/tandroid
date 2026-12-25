// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class mt extends fo9 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ mt(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // fo9
    public final void d(Rect rect, View view, RecyclerView recyclerView, so9 so9Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                qt qtVar = (qt) obj;
                int b2 = recyclerView.W(view).b();
                if (b2 == 0) {
                    rect.left = cn.M(18.0f);
                }
                if (b2 != qtVar.getAdapter().b() - 1) {
                    int b3 = qtVar.getAdapter().b();
                    if (b3 != 4) {
                        rect.right = cn.M(24.0f);
                        break;
                    } else {
                        rect.right = ((qtVar.getWidth() - cn.M(36.0f)) - (cn.M(58.0f) * b3)) / (b3 - 1);
                        break;
                    }
                } else {
                    rect.right = cn.M(18.0f);
                    break;
                }
            case 1:
                cu0 cu0Var = (cu0) obj;
                if (!(view instanceof d1b)) {
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                } else {
                    cu0Var.a((d1b) view);
                    int i = cu0Var.f.b;
                    rect.set(0, 0, i, i);
                    break;
                }
            case 2:
                if (RecyclerView.U(view) == ((ArrayList) obj).size() - 1) {
                    rect.bottom = cn.M(4.0f);
                    break;
                }
                break;
            case 3:
                st3 st3Var = (st3) obj;
                if (st3Var.J0 > 0.0f && RecyclerView.U(view) == 0) {
                    rect.bottom += (int) st3Var.J0;
                    break;
                }
                break;
            case 4:
                rect.right = ((k34) obj).e.C1(RecyclerView.U(view)) ? 0 : cn.M(4.0f);
                rect.bottom = cn.M(4.0f);
                break;
            case 5:
                boolean z = view instanceof l54;
                hy hyVar = ((m54) obj).p1;
                if (!z) {
                    hyVar.getClass();
                    if (RecyclerView.U(view) == 1) {
                        rect.top = cn.M(14.0f);
                        break;
                    }
                } else {
                    rect.left = -hyVar.getPaddingLeft();
                    rect.right = -hyVar.getPaddingRight();
                    break;
                }
                break;
            case 6:
                n94 n94Var = (n94) obj;
                a84 a84Var = n94Var.T;
                if (!(view instanceof lmb)) {
                    if (!(view instanceof un9) && !(view instanceof f84)) {
                        if (view instanceof yg0) {
                            rect.bottom = cn.M(12.0f);
                            break;
                        }
                    } else {
                        rect.left = -a84Var.getPaddingLeft();
                        rect.right = -a84Var.getPaddingRight();
                        if (view instanceof f84) {
                            rect.top = cn.M(8.0f);
                            break;
                        }
                    }
                } else {
                    rect.left = cn.M(5.0f);
                    rect.right = cn.M(5.0f);
                    if (RecyclerView.U(view) + 1 > n94Var.V.I && !yuc.h(n94Var.g1).p() && !n94Var.Y0) {
                        rect.top = cn.M(10.0f);
                        break;
                    }
                }
                break;
            case 7:
                u42 u42Var = (u42) obj;
                rect.set(0, 0, u42Var.b, (!(view.getLayoutParams() instanceof vh5) || ((vh5) view.getLayoutParams()).f == 1) ? u42Var.b : 0);
                break;
            case 8:
                if (RecyclerView.U(view) == ((aj7) obj).c.size() - 1) {
                    rect.bottom = cn.M(4.0f);
                    break;
                }
                break;
            case 9:
                super.d(rect, view, recyclerView, so9Var);
                wv7 wv7Var = (wv7) obj;
                if (RecyclerView.U(view) == wv7Var.W1.size()) {
                    rect.bottom = wv7Var.f2;
                    break;
                }
                break;
            case 10:
                int U = RecyclerView.U(view);
                vj8 vj8Var = (vj8) obj;
                int i2 = vj8Var.f0;
                if (U >= i2) {
                    int i3 = vj8Var.j0;
                    if (U < i2 + i3) {
                        int i4 = U - i2;
                        int i5 = i4 / 3;
                        boolean z2 = i5 == 0;
                        boolean z3 = i5 == (i3 - 1) / 3;
                        int i6 = i4 % 3;
                        boolean z4 = i6 == 0;
                        boolean z5 = i6 == 2;
                        rect.top = z2 ? cn.M(8.0f) : 0;
                        rect.bottom = z3 ? cn.M(8.0f) : 0;
                        rect.left = z4 ? cn.M(10.0f) : 0;
                        rect.right = z5 ? cn.M(10.0f) : 0;
                        break;
                    }
                }
                break;
            case 11:
                super.d(rect, view, recyclerView, so9Var);
                fka fkaVar = (fka) obj;
                if (RecyclerView.U(view) == fkaVar.X1.size()) {
                    rect.bottom = fkaVar.j2;
                    break;
                }
                break;
            default:
                super.d(rect, view, recyclerView, so9Var);
                svc svcVar = (svc) obj;
                if (RecyclerView.U(view) == svcVar.Z1.size()) {
                    rect.bottom = svcVar.j2;
                    break;
                }
                break;
        }
    }
}
