// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class kr extends db9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kr(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // db9
    public final void d(Rect rect, View view, RecyclerView recyclerView, rb9 rb9Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                or orVar = (or) obj;
                int b2 = recyclerView.U(view).b();
                if (b2 == 0) {
                    rect.left = hl.M(18.0f);
                }
                if (b2 != orVar.getAdapter().b() - 1) {
                    int b3 = orVar.getAdapter().b();
                    if (b3 != 4) {
                        rect.right = hl.M(24.0f);
                        break;
                    } else {
                        rect.right = ((orVar.getWidth() - hl.M(36.0f)) - (hl.M(58.0f) * b3)) / (b3 - 1);
                        break;
                    }
                } else {
                    rect.right = hl.M(18.0f);
                    break;
                }
            case 1:
                if (RecyclerView.S(view) == ((ArrayList) obj).size() - 1) {
                    rect.bottom = hl.M(4.0f);
                    break;
                }
                break;
            case 2:
                on3 on3Var = (on3) obj;
                if (on3Var.G0 > 0.0f && RecyclerView.S(view) == 0) {
                    rect.bottom += (int) on3Var.G0;
                    break;
                }
                break;
            case 3:
                rect.right = ((tw3) obj).e.C1(RecyclerView.S(view)) ? 0 : hl.M(4.0f);
                rect.bottom = hl.M(4.0f);
                break;
            case 4:
                boolean z = view instanceof wy3;
                hw hwVar = ((xy3) obj).q1;
                if (!z) {
                    hwVar.getClass();
                    if (RecyclerView.S(view) == 1) {
                        rect.top = hl.M(14.0f);
                        break;
                    }
                } else {
                    rect.left = -hwVar.getPaddingLeft();
                    rect.right = -hwVar.getPaddingRight();
                    break;
                }
                break;
            case 5:
                a34 a34Var = (a34) obj;
                n14 n14Var = a34Var.Q;
                if (!(view instanceof p7b)) {
                    if (!(view instanceof ra9) && !(view instanceof s14)) {
                        if (view instanceof de0) {
                            rect.bottom = hl.M(12.0f);
                            break;
                        }
                    } else {
                        rect.left = -n14Var.getPaddingLeft();
                        rect.right = -n14Var.getPaddingRight();
                        if (view instanceof s14) {
                            rect.top = hl.M(8.0f);
                            break;
                        }
                    }
                } else {
                    rect.left = hl.M(5.0f);
                    rect.right = hl.M(5.0f);
                    if (RecyclerView.S(view) + 1 > a34Var.S.F && !wec.h(a34Var.d1).p() && !a34Var.V0) {
                        rect.top = hl.M(10.0f);
                        break;
                    }
                }
                break;
            case 6:
                if (RecyclerView.S(view) == ((j87) obj).c.size() - 1) {
                    rect.bottom = hl.M(4.0f);
                    break;
                }
                break;
            case 7:
                super.d(rect, view, recyclerView, rb9Var);
                bl7 bl7Var = (bl7) obj;
                if (RecyclerView.S(view) == bl7Var.X1.size()) {
                    rect.bottom = bl7Var.g2;
                    break;
                }
                break;
            case 8:
                int S = RecyclerView.S(view);
                g78 g78Var = (g78) obj;
                int i = g78Var.c0;
                if (S >= i) {
                    int i2 = g78Var.g0;
                    if (S < i + i2) {
                        int i3 = S - i;
                        int i4 = i3 / 3;
                        boolean z2 = i4 == 0;
                        boolean z3 = i4 == (i2 - 1) / 3;
                        int i5 = i3 % 3;
                        boolean z4 = i5 == 0;
                        boolean z5 = i5 == 2;
                        rect.top = z2 ? hl.M(8.0f) : 0;
                        rect.bottom = z3 ? hl.M(8.0f) : 0;
                        rect.left = z4 ? hl.M(10.0f) : 0;
                        rect.right = z5 ? hl.M(10.0f) : 0;
                        break;
                    }
                }
                break;
            case 9:
                super.d(rect, view, recyclerView, rb9Var);
                l6a l6aVar = (l6a) obj;
                if (RecyclerView.S(view) == l6aVar.Y1.size()) {
                    rect.bottom = l6aVar.k2;
                    break;
                }
                break;
            default:
                super.d(rect, view, recyclerView, rb9Var);
                qfc qfcVar = (qfc) obj;
                if (RecyclerView.S(view) == qfcVar.a2.size()) {
                    rect.bottom = qfcVar.k2;
                    break;
                }
                break;
        }
    }
}
