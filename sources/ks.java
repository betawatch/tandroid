// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ks extends ga9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ks(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ga9
    public final void d(Rect rect, View view, RecyclerView recyclerView, ua9 ua9Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                os osVar = (os) obj;
                int b2 = recyclerView.U(view).b();
                if (b2 == 0) {
                    rect.left = hm.L(18.0f);
                }
                if (b2 != osVar.getAdapter().b() - 1) {
                    int b3 = osVar.getAdapter().b();
                    if (b3 != 4) {
                        rect.right = hm.L(24.0f);
                        break;
                    } else {
                        rect.right = ((osVar.getWidth() - hm.L(36.0f)) - (hm.L(58.0f) * b3)) / (b3 - 1);
                        break;
                    }
                } else {
                    rect.right = hm.L(18.0f);
                    break;
                }
            case 1:
                if (RecyclerView.S(view) == ((ArrayList) obj).size() - 1) {
                    rect.bottom = hm.L(4.0f);
                    break;
                }
                break;
            case 2:
                io3 io3Var = (io3) obj;
                if (io3Var.G0 > 0.0f && RecyclerView.S(view) == 0) {
                    rect.bottom += (int) io3Var.G0;
                    break;
                }
                break;
            case 3:
                rect.right = ((ox3) obj).e.C1(RecyclerView.S(view)) ? 0 : hm.L(4.0f);
                rect.bottom = hm.L(4.0f);
                break;
            case 4:
                boolean z = view instanceof pz3;
                hx hxVar = ((qz3) obj).q1;
                if (!z) {
                    hxVar.getClass();
                    if (RecyclerView.S(view) == 1) {
                        rect.top = hm.L(14.0f);
                        break;
                    }
                } else {
                    rect.left = -hxVar.getPaddingLeft();
                    rect.right = -hxVar.getPaddingRight();
                    break;
                }
                break;
            case 5:
                t34 t34Var = (t34) obj;
                g24 g24Var = t34Var.Q;
                if (!(view instanceof q6b)) {
                    if (!(view instanceof u99) && !(view instanceof l24)) {
                        if (view instanceof df0) {
                            rect.bottom = hm.L(12.0f);
                            break;
                        }
                    } else {
                        rect.left = -g24Var.getPaddingLeft();
                        rect.right = -g24Var.getPaddingRight();
                        if (view instanceof l24) {
                            rect.top = hm.L(8.0f);
                            break;
                        }
                    }
                } else {
                    rect.left = hm.L(5.0f);
                    rect.right = hm.L(5.0f);
                    if (RecyclerView.S(view) + 1 > t34Var.S.F && !aec.h(t34Var.d1).p() && !t34Var.V0) {
                        rect.top = hm.L(10.0f);
                        break;
                    }
                }
                break;
            case 6:
                if (RecyclerView.S(view) == ((b87) obj).c.size() - 1) {
                    rect.bottom = hm.L(4.0f);
                    break;
                }
                break;
            case 7:
                super.d(rect, view, recyclerView, ua9Var);
                uk7 uk7Var = (uk7) obj;
                if (RecyclerView.S(view) == uk7Var.X1.size()) {
                    rect.bottom = uk7Var.g2;
                    break;
                }
                break;
            case 8:
                int S = RecyclerView.S(view);
                i68 i68Var = (i68) obj;
                int i = i68Var.c0;
                if (S >= i) {
                    int i2 = i68Var.g0;
                    if (S < i + i2) {
                        int i3 = S - i;
                        int i4 = i3 / 3;
                        boolean z2 = i4 == 0;
                        boolean z3 = i4 == (i2 - 1) / 3;
                        int i5 = i3 % 3;
                        boolean z4 = i5 == 0;
                        boolean z5 = i5 == 2;
                        rect.top = z2 ? hm.L(8.0f) : 0;
                        rect.bottom = z3 ? hm.L(8.0f) : 0;
                        rect.left = z4 ? hm.L(10.0f) : 0;
                        rect.right = z5 ? hm.L(10.0f) : 0;
                        break;
                    }
                }
                break;
            case 9:
                super.d(rect, view, recyclerView, ua9Var);
                l5a l5aVar = (l5a) obj;
                if (RecyclerView.S(view) == l5aVar.Y1.size()) {
                    rect.bottom = l5aVar.k2;
                    break;
                }
                break;
            default:
                super.d(rect, view, recyclerView, ua9Var);
                uec uecVar = (uec) obj;
                if (RecyclerView.S(view) == uecVar.a2.size()) {
                    rect.bottom = uecVar.k2;
                    break;
                }
                break;
        }
    }
}
