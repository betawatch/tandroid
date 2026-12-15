// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ks extends pg9 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ ks(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // pg9
    public final void d(Rect rect, View view, RecyclerView recyclerView, ch9 ch9Var) {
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
                rect.right = ((kz3) obj).e.C1(RecyclerView.T(view)) ? 0 : bm.M(4.0f);
                rect.bottom = bm.M(4.0f);
                break;
            case 4:
                boolean z = view instanceof l14;
                ex exVar = ((m14) obj).m1;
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
                p54 p54Var = (p54) obj;
                c44 c44Var = p54Var.Q;
                if (!(view instanceof sdb)) {
                    if (!(view instanceof eg9) && !(view instanceof h44)) {
                        if (view instanceof mf0) {
                            rect.bottom = bm.M(12.0f);
                            break;
                        }
                    } else {
                        rect.left = -c44Var.getPaddingLeft();
                        rect.right = -c44Var.getPaddingRight();
                        if (view instanceof h44) {
                            rect.top = bm.M(8.0f);
                            break;
                        }
                    }
                } else {
                    rect.left = bm.M(5.0f);
                    rect.right = bm.M(5.0f);
                    if (RecyclerView.T(view) + 1 > p54Var.S.F && !glc.h(p54Var.d1).p() && !p54Var.V0) {
                        rect.top = bm.M(10.0f);
                        break;
                    }
                }
                break;
            case 6:
                x22 x22Var = (x22) obj;
                rect.set(0, 0, x22Var.b, (!(view.getLayoutParams() instanceof ac5) || ((ac5) view.getLayoutParams()).f == 1) ? x22Var.b : 0);
                break;
            case 7:
                if (RecyclerView.T(view) == ((mc7) obj).c.size() - 1) {
                    rect.bottom = bm.M(4.0f);
                    break;
                }
                break;
            case 8:
                super.d(rect, view, recyclerView, ch9Var);
                cp7 cp7Var = (cp7) obj;
                if (RecyclerView.T(view) == cp7Var.T1.size()) {
                    rect.bottom = cp7Var.c2;
                    break;
                }
                break;
            case 9:
                int T = RecyclerView.T(view);
                rc8 rc8Var = (rc8) obj;
                int i = rc8Var.c0;
                if (T >= i) {
                    int i2 = rc8Var.g0;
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
                super.d(rect, view, recyclerView, ch9Var);
                sba sbaVar = (sba) obj;
                if (RecyclerView.T(view) == sbaVar.U1.size()) {
                    rect.bottom = sbaVar.g2;
                    break;
                }
                break;
            default:
                super.d(rect, view, recyclerView, ch9Var);
                amc amcVar = (amc) obj;
                if (RecyclerView.T(view) == amcVar.W1.size()) {
                    rect.bottom = amcVar.g2;
                    break;
                }
                break;
        }
    }
}
