// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class kr extends x99 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kr(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // x99
    public final void d(Rect rect, View view, RecyclerView recyclerView, ka9 ka9Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                or orVar = (or) obj;
                int b2 = recyclerView.U(view).b();
                if (b2 == 0) {
                    rect.left = gl.M(18.0f);
                }
                if (b2 != orVar.getAdapter().b() - 1) {
                    int b3 = orVar.getAdapter().b();
                    if (b3 != 4) {
                        rect.right = gl.M(24.0f);
                        break;
                    } else {
                        rect.right = ((orVar.getWidth() - gl.M(36.0f)) - (gl.M(58.0f) * b3)) / (b3 - 1);
                        break;
                    }
                } else {
                    rect.right = gl.M(18.0f);
                    break;
                }
            case 1:
                if (RecyclerView.S(view) == ((ArrayList) obj).size() - 1) {
                    rect.bottom = gl.M(4.0f);
                    break;
                }
                break;
            case 2:
                ln3 ln3Var = (ln3) obj;
                if (ln3Var.G0 > 0.0f && RecyclerView.S(view) == 0) {
                    rect.bottom += (int) ln3Var.G0;
                    break;
                }
                break;
            case 3:
                rect.right = ((qw3) obj).e.C1(RecyclerView.S(view)) ? 0 : gl.M(4.0f);
                rect.bottom = gl.M(4.0f);
                break;
            case 4:
                boolean z = view instanceof ty3;
                hw hwVar = ((uy3) obj).q1;
                if (!z) {
                    hwVar.getClass();
                    if (RecyclerView.S(view) == 1) {
                        rect.top = gl.M(14.0f);
                        break;
                    }
                } else {
                    rect.left = -hwVar.getPaddingLeft();
                    rect.right = -hwVar.getPaddingRight();
                    break;
                }
                break;
            case 5:
                x24 x24Var = (x24) obj;
                k14 k14Var = x24Var.Q;
                if (!(view instanceof j6b)) {
                    if (!(view instanceof l99) && !(view instanceof p14)) {
                        if (view instanceof de0) {
                            rect.bottom = gl.M(12.0f);
                            break;
                        }
                    } else {
                        rect.left = -k14Var.getPaddingLeft();
                        rect.right = -k14Var.getPaddingRight();
                        if (view instanceof p14) {
                            rect.top = gl.M(8.0f);
                            break;
                        }
                    }
                } else {
                    rect.left = gl.M(5.0f);
                    rect.right = gl.M(5.0f);
                    if (RecyclerView.S(view) + 1 > x24Var.S.F && !pdc.h(x24Var.d1).p() && !x24Var.V0) {
                        rect.top = gl.M(10.0f);
                        break;
                    }
                }
                break;
            case 6:
                if (RecyclerView.S(view) == ((h77) obj).c.size() - 1) {
                    rect.bottom = gl.M(4.0f);
                    break;
                }
                break;
            case 7:
                super.d(rect, view, recyclerView, ka9Var);
                zj7 zj7Var = (zj7) obj;
                if (RecyclerView.S(view) == zj7Var.X1.size()) {
                    rect.bottom = zj7Var.g2;
                    break;
                }
                break;
            case 8:
                int S = RecyclerView.S(view);
                z58 z58Var = (z58) obj;
                int i = z58Var.c0;
                if (S >= i) {
                    int i2 = z58Var.g0;
                    if (S < i + i2) {
                        int i3 = S - i;
                        int i4 = i3 / 3;
                        boolean z2 = i4 == 0;
                        boolean z3 = i4 == (i2 - 1) / 3;
                        int i5 = i3 % 3;
                        boolean z4 = i5 == 0;
                        boolean z5 = i5 == 2;
                        rect.top = z2 ? gl.M(8.0f) : 0;
                        rect.bottom = z3 ? gl.M(8.0f) : 0;
                        rect.left = z4 ? gl.M(10.0f) : 0;
                        rect.right = z5 ? gl.M(10.0f) : 0;
                        break;
                    }
                }
                break;
            case 9:
                super.d(rect, view, recyclerView, ka9Var);
                e5a e5aVar = (e5a) obj;
                if (RecyclerView.S(view) == e5aVar.Y1.size()) {
                    rect.bottom = e5aVar.k2;
                    break;
                }
                break;
            default:
                super.d(rect, view, recyclerView, ka9Var);
                jec jecVar = (jec) obj;
                if (RecyclerView.S(view) == jecVar.a2.size()) {
                    rect.bottom = jecVar.k2;
                    break;
                }
                break;
        }
    }
}
