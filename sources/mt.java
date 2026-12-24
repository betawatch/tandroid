// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class mt extends fp9 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ mt(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // fp9
    public final void d(Rect rect, View view, RecyclerView recyclerView, sp9 sp9Var) {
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
                du0 du0Var = (du0) obj;
                if (!(view instanceof d2b)) {
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                } else {
                    du0Var.a((d2b) view);
                    int i = du0Var.f.b;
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
                ut3 ut3Var = (ut3) obj;
                if (ut3Var.J0 > 0.0f && RecyclerView.U(view) == 0) {
                    rect.bottom += (int) ut3Var.J0;
                    break;
                }
                break;
            case 4:
                rect.right = ((m34) obj).e.C1(RecyclerView.U(view)) ? 0 : cn.M(4.0f);
                rect.bottom = cn.M(4.0f);
                break;
            case 5:
                boolean z = view instanceof n54;
                hy hyVar = ((o54) obj).p1;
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
                p94 p94Var = (p94) obj;
                c84 c84Var = p94Var.T;
                if (!(view instanceof knb)) {
                    if (!(view instanceof uo9) && !(view instanceof h84)) {
                        if (view instanceof yg0) {
                            rect.bottom = cn.M(12.0f);
                            break;
                        }
                    } else {
                        rect.left = -c84Var.getPaddingLeft();
                        rect.right = -c84Var.getPaddingRight();
                        if (view instanceof h84) {
                            rect.top = cn.M(8.0f);
                            break;
                        }
                    }
                } else {
                    rect.left = cn.M(5.0f);
                    rect.right = cn.M(5.0f);
                    if (RecyclerView.U(view) + 1 > p94Var.V.I && !hwc.h(p94Var.g1).p() && !p94Var.Y0) {
                        rect.top = cn.M(10.0f);
                        break;
                    }
                }
                break;
            case 7:
                w42 w42Var = (w42) obj;
                rect.set(0, 0, w42Var.b, (!(view.getLayoutParams() instanceof zh5) || ((zh5) view.getLayoutParams()).f == 1) ? w42Var.b : 0);
                break;
            case 8:
                if (RecyclerView.U(view) == ((oj7) obj).c.size() - 1) {
                    rect.bottom = cn.M(4.0f);
                    break;
                }
                break;
            case 9:
                super.d(rect, view, recyclerView, sp9Var);
                kw7 kw7Var = (kw7) obj;
                if (RecyclerView.U(view) == kw7Var.W1.size()) {
                    rect.bottom = kw7Var.f2;
                    break;
                }
                break;
            case 10:
                int U = RecyclerView.U(view);
                wk8 wk8Var = (wk8) obj;
                int i2 = wk8Var.f0;
                if (U >= i2) {
                    int i3 = wk8Var.j0;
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
                super.d(rect, view, recyclerView, sp9Var);
                gla glaVar = (gla) obj;
                if (RecyclerView.U(view) == glaVar.X1.size()) {
                    rect.bottom = glaVar.j2;
                    break;
                }
                break;
            default:
                super.d(rect, view, recyclerView, sp9Var);
                bxc bxcVar = (bxc) obj;
                if (RecyclerView.U(view) == bxcVar.Z1.size()) {
                    rect.bottom = bxcVar.j2;
                    break;
                }
                break;
        }
    }
}
