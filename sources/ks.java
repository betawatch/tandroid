// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ks extends mi9 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ ks(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // mi9
    public final void d(Rect rect, View view, RecyclerView recyclerView, zi9 zi9Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                os osVar = (os) obj;
                int b2 = recyclerView.W(view).b();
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
                ls0 ls0Var = (ls0) obj;
                if (!(view instanceof nua)) {
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                } else {
                    ls0Var.a((nua) view);
                    int i = ls0Var.f.b;
                    rect.set(0, 0, i, i);
                    break;
                }
            case 2:
                if (RecyclerView.U(view) == ((ArrayList) obj).size() - 1) {
                    rect.bottom = bm.M(4.0f);
                    break;
                }
                break;
            case 3:
                cq3 cq3Var = (cq3) obj;
                if (cq3Var.G0 > 0.0f && RecyclerView.U(view) == 0) {
                    rect.bottom += (int) cq3Var.G0;
                    break;
                }
                break;
            case 4:
                rect.right = ((jz3) obj).e.C1(RecyclerView.U(view)) ? 0 : bm.M(4.0f);
                rect.bottom = bm.M(4.0f);
                break;
            case 5:
                boolean z = view instanceof k14;
                ex exVar = ((l14) obj).m1;
                if (!z) {
                    exVar.getClass();
                    if (RecyclerView.U(view) == 1) {
                        rect.top = bm.M(14.0f);
                        break;
                    }
                } else {
                    rect.left = -exVar.getPaddingLeft();
                    rect.right = -exVar.getPaddingRight();
                    break;
                }
                break;
            case 6:
                n54 n54Var = (n54) obj;
                a44 a44Var = n54Var.Q;
                if (!(view instanceof pfb)) {
                    if (!(view instanceof bi9) && !(view instanceof f44)) {
                        if (view instanceof mf0) {
                            rect.bottom = bm.M(12.0f);
                            break;
                        }
                    } else {
                        rect.left = -a44Var.getPaddingLeft();
                        rect.right = -a44Var.getPaddingRight();
                        if (view instanceof f44) {
                            rect.top = bm.M(8.0f);
                            break;
                        }
                    }
                } else {
                    rect.left = bm.M(5.0f);
                    rect.right = bm.M(5.0f);
                    if (RecyclerView.U(view) + 1 > n54Var.S.F && !znc.h(n54Var.d1).p() && !n54Var.V0) {
                        rect.top = bm.M(10.0f);
                        break;
                    }
                }
                break;
            case 7:
                q22 q22Var = (q22) obj;
                rect.set(0, 0, q22Var.b, (!(view.getLayoutParams() instanceof ic5) || ((ic5) view.getLayoutParams()).f == 1) ? q22Var.b : 0);
                break;
            case 8:
                if (RecyclerView.U(view) == ((pd7) obj).c.size() - 1) {
                    rect.bottom = bm.M(4.0f);
                    break;
                }
                break;
            case 9:
                super.d(rect, view, recyclerView, zi9Var);
                gq7 gq7Var = (gq7) obj;
                if (RecyclerView.U(view) == gq7Var.T1.size()) {
                    rect.bottom = gq7Var.c2;
                    break;
                }
                break;
            case 10:
                int U = RecyclerView.U(view);
                he8 he8Var = (he8) obj;
                int i2 = he8Var.c0;
                if (U >= i2) {
                    int i3 = he8Var.g0;
                    if (U < i2 + i3) {
                        int i4 = U - i2;
                        int i5 = i4 / 3;
                        boolean z2 = i5 == 0;
                        boolean z3 = i5 == (i3 - 1) / 3;
                        int i6 = i4 % 3;
                        boolean z4 = i6 == 0;
                        boolean z5 = i6 == 2;
                        rect.top = z2 ? bm.M(8.0f) : 0;
                        rect.bottom = z3 ? bm.M(8.0f) : 0;
                        rect.left = z4 ? bm.M(10.0f) : 0;
                        rect.right = z5 ? bm.M(10.0f) : 0;
                        break;
                    }
                }
                break;
            case 11:
                super.d(rect, view, recyclerView, zi9Var);
                pda pdaVar = (pda) obj;
                if (RecyclerView.U(view) == pdaVar.U1.size()) {
                    rect.bottom = pdaVar.g2;
                    break;
                }
                break;
            default:
                super.d(rect, view, recyclerView, zi9Var);
                toc tocVar = (toc) obj;
                if (RecyclerView.U(view) == tocVar.W1.size()) {
                    rect.bottom = tocVar.g2;
                    break;
                }
                break;
        }
    }
}
