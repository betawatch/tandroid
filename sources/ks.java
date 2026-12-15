// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ks extends og9 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ ks(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // og9
    public final void d(Rect rect, View view, RecyclerView recyclerView, bh9 bh9Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                os osVar = (os) obj;
                int b2 = recyclerView.V(view).b();
                if (b2 == 0) {
                    rect.left = bm.M(18.0f);
                }
                if (b2 != osVar.getAdapter().b() - 1) {
                    int b3 = osVar.getAdapter().b();
                    if (b3 != 4) {
                        rect.right = bm.M(24.0f);
                        break;
                    } else {
                        rect.right = ((osVar.getWidth() - bm.M(36.0f)) - (bm.M(58.0f) * b3)) / (b3 - 1);
                        break;
                    }
                } else {
                    rect.right = bm.M(18.0f);
                    break;
                }
            case 1:
                if (RecyclerView.T(view) == ((ArrayList) obj).size() - 1) {
                    rect.bottom = bm.M(4.0f);
                    break;
                }
                break;
            case 2:
                zp3 zp3Var = (zp3) obj;
                if (zp3Var.G0 > 0.0f && RecyclerView.T(view) == 0) {
                    rect.bottom += (int) zp3Var.G0;
                    break;
                }
                break;
            case 3:
                rect.right = ((jz3) obj).e.C1(RecyclerView.T(view)) ? 0 : bm.M(4.0f);
                rect.bottom = bm.M(4.0f);
                break;
            case 4:
                boolean z = view instanceof k14;
                ex exVar = ((l14) obj).m1;
                if (!z) {
                    exVar.getClass();
                    if (RecyclerView.T(view) == 1) {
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
                o54 o54Var = (o54) obj;
                b44 b44Var = o54Var.Q;
                if (!(view instanceof rdb)) {
                    if (!(view instanceof dg9) && !(view instanceof g44)) {
                        if (view instanceof mf0) {
                            rect.bottom = bm.M(12.0f);
                            break;
                        }
                    } else {
                        rect.left = -b44Var.getPaddingLeft();
                        rect.right = -b44Var.getPaddingRight();
                        if (view instanceof g44) {
                            rect.top = bm.M(8.0f);
                            break;
                        }
                    }
                } else {
                    rect.left = bm.M(5.0f);
                    rect.right = bm.M(5.0f);
                    if (RecyclerView.T(view) + 1 > o54Var.S.F && !dlc.h(o54Var.d1).p() && !o54Var.V0) {
                        rect.top = bm.M(10.0f);
                        break;
                    }
                }
                break;
            case 6:
                x22 x22Var = (x22) obj;
                rect.set(0, 0, x22Var.b, (!(view.getLayoutParams() instanceof zb5) || ((zb5) view.getLayoutParams()).f == 1) ? x22Var.b : 0);
                break;
            case 7:
                if (RecyclerView.T(view) == ((lc7) obj).c.size() - 1) {
                    rect.bottom = bm.M(4.0f);
                    break;
                }
                break;
            case 8:
                super.d(rect, view, recyclerView, bh9Var);
                bp7 bp7Var = (bp7) obj;
                if (RecyclerView.T(view) == bp7Var.T1.size()) {
                    rect.bottom = bp7Var.c2;
                    break;
                }
                break;
            case 9:
                int T = RecyclerView.T(view);
                qc8 qc8Var = (qc8) obj;
                int i = qc8Var.c0;
                if (T >= i) {
                    int i2 = qc8Var.g0;
                    if (T < i + i2) {
                        int i3 = T - i;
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
            case 10:
                super.d(rect, view, recyclerView, bh9Var);
                rba rbaVar = (rba) obj;
                if (RecyclerView.T(view) == rbaVar.U1.size()) {
                    rect.bottom = rbaVar.g2;
                    break;
                }
                break;
            default:
                super.d(rect, view, recyclerView, bh9Var);
                ylc ylcVar = (ylc) obj;
                if (RecyclerView.T(view) == ylcVar.W1.size()) {
                    rect.bottom = ylcVar.g2;
                    break;
                }
                break;
        }
    }
}
