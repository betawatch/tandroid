// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class cs extends oe9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cs(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // oe9
    public final void d(Rect rect, View view, RecyclerView recyclerView, bf9 bf9Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                gs gsVar = (gs) obj;
                int b2 = recyclerView.U(view).b();
                if (b2 == 0) {
                    rect.left = ul.M(18.0f);
                }
                if (b2 != gsVar.getAdapter().b() - 1) {
                    int b3 = gsVar.getAdapter().b();
                    if (b3 != 4) {
                        rect.right = ul.M(24.0f);
                        break;
                    } else {
                        rect.right = ((gsVar.getWidth() - ul.M(36.0f)) - (ul.M(58.0f) * b3)) / (b3 - 1);
                        break;
                    }
                } else {
                    rect.right = ul.M(18.0f);
                    break;
                }
            case 1:
                if (RecyclerView.S(view) == ((ArrayList) obj).size() - 1) {
                    rect.bottom = ul.M(4.0f);
                    break;
                }
                break;
            case 2:
                ip3 ip3Var = (ip3) obj;
                if (ip3Var.G0 > 0.0f && RecyclerView.S(view) == 0) {
                    rect.bottom += (int) ip3Var.G0;
                    break;
                }
                break;
            case 3:
                rect.right = ((ry3) obj).e.C1(RecyclerView.S(view)) ? 0 : ul.M(4.0f);
                rect.bottom = ul.M(4.0f);
                break;
            case 4:
                boolean z = view instanceof s04;
                zw zwVar = ((t04) obj).m1;
                if (!z) {
                    zwVar.getClass();
                    if (RecyclerView.S(view) == 1) {
                        rect.top = ul.M(14.0f);
                        break;
                    }
                } else {
                    rect.left = -zwVar.getPaddingLeft();
                    rect.right = -zwVar.getPaddingRight();
                    break;
                }
                break;
            case 5:
                w44 w44Var = (w44) obj;
                j34 j34Var = w44Var.Q;
                if (!(view instanceof kbb)) {
                    if (!(view instanceof ce9) && !(view instanceof o34)) {
                        if (view instanceof gf0) {
                            rect.bottom = ul.M(12.0f);
                            break;
                        }
                    } else {
                        rect.left = -j34Var.getPaddingLeft();
                        rect.right = -j34Var.getPaddingRight();
                        if (view instanceof o34) {
                            rect.top = ul.M(8.0f);
                            break;
                        }
                    }
                } else {
                    rect.left = ul.M(5.0f);
                    rect.right = ul.M(5.0f);
                    if (RecyclerView.S(view) + 1 > w44Var.S.F && !uic.h(w44Var.d1).p() && !w44Var.V0) {
                        rect.top = ul.M(10.0f);
                        break;
                    }
                }
                break;
            case 6:
                if (RecyclerView.S(view) == ((ua7) obj).c.size() - 1) {
                    rect.bottom = ul.M(4.0f);
                    break;
                }
                break;
            case 7:
                super.d(rect, view, recyclerView, bf9Var);
                in7 in7Var = (in7) obj;
                if (RecyclerView.S(view) == in7Var.T1.size()) {
                    rect.bottom = in7Var.c2;
                    break;
                }
                break;
            case 8:
                int S = RecyclerView.S(view);
                pa8 pa8Var = (pa8) obj;
                int i = pa8Var.c0;
                if (S >= i) {
                    int i2 = pa8Var.g0;
                    if (S < i + i2) {
                        int i3 = S - i;
                        int i4 = i3 / 3;
                        boolean z2 = i4 == 0;
                        boolean z3 = i4 == (i2 - 1) / 3;
                        int i5 = i3 % 3;
                        boolean z4 = i5 == 0;
                        boolean z5 = i5 == 2;
                        rect.top = z2 ? ul.M(8.0f) : 0;
                        rect.bottom = z3 ? ul.M(8.0f) : 0;
                        rect.left = z4 ? ul.M(10.0f) : 0;
                        rect.right = z5 ? ul.M(10.0f) : 0;
                        break;
                    }
                }
                break;
            case 9:
                super.d(rect, view, recyclerView, bf9Var);
                w9a w9aVar = (w9a) obj;
                if (RecyclerView.S(view) == w9aVar.U1.size()) {
                    rect.bottom = w9aVar.g2;
                    break;
                }
                break;
            default:
                super.d(rect, view, recyclerView, bf9Var);
                pjc pjcVar = (pjc) obj;
                if (RecyclerView.S(view) == pjcVar.W1.size()) {
                    rect.bottom = pjcVar.g2;
                    break;
                }
                break;
        }
    }
}
