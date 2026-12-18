// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ls extends mn9 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ ls(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // mn9
    public final void d(Rect rect, View view, RecyclerView recyclerView, zn9 zn9Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ps psVar = (ps) obj;
                int b2 = recyclerView.W(view).b();
                if (b2 == 0) {
                    rect.left = cm.M(18.0f);
                }
                if (b2 != psVar.getAdapter().b() - 1) {
                    int b3 = psVar.getAdapter().b();
                    if (b3 != 4) {
                        rect.right = cm.M(24.0f);
                        break;
                    } else {
                        rect.right = ((psVar.getWidth() - cm.M(36.0f)) - (cm.M(58.0f) * b3)) / (b3 - 1);
                        break;
                    }
                } else {
                    rect.right = cm.M(18.0f);
                    break;
                }
            case 1:
                dt0 dt0Var = (dt0) obj;
                if (!(view instanceof p0b)) {
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                } else {
                    dt0Var.a((p0b) view);
                    int i = dt0Var.f.b;
                    rect.set(0, 0, i, i);
                    break;
                }
            case 2:
                if (RecyclerView.U(view) == ((ArrayList) obj).size() - 1) {
                    rect.bottom = cm.M(4.0f);
                    break;
                }
                break;
            case 3:
                ns3 ns3Var = (ns3) obj;
                if (ns3Var.J0 > 0.0f && RecyclerView.U(view) == 0) {
                    rect.bottom += (int) ns3Var.J0;
                    break;
                }
                break;
            case 4:
                rect.right = ((e24) obj).e.C1(RecyclerView.U(view)) ? 0 : cm.M(4.0f);
                rect.bottom = cm.M(4.0f);
                break;
            case 5:
                boolean z = view instanceof g44;
                gx gxVar = ((h44) obj).p1;
                if (!z) {
                    gxVar.getClass();
                    if (RecyclerView.U(view) == 1) {
                        rect.top = cm.M(14.0f);
                        break;
                    }
                } else {
                    rect.left = -gxVar.getPaddingLeft();
                    rect.right = -gxVar.getPaddingRight();
                    break;
                }
                break;
            case 6:
                i84 i84Var = (i84) obj;
                v64 v64Var = i84Var.T;
                if (!(view instanceof mlb)) {
                    if (!(view instanceof bn9) && !(view instanceof a74)) {
                        if (view instanceof xf0) {
                            rect.bottom = cm.M(12.0f);
                            break;
                        }
                    } else {
                        rect.left = -v64Var.getPaddingLeft();
                        rect.right = -v64Var.getPaddingRight();
                        if (view instanceof a74) {
                            rect.top = cm.M(8.0f);
                            break;
                        }
                    }
                } else {
                    rect.left = cm.M(5.0f);
                    rect.right = cm.M(5.0f);
                    if (RecyclerView.U(view) + 1 > i84Var.V.I && !ztc.h(i84Var.g1).p() && !i84Var.Y0) {
                        rect.top = cm.M(10.0f);
                        break;
                    }
                }
                break;
            case 7:
                z32 z32Var = (z32) obj;
                rect.set(0, 0, z32Var.b, (!(view.getLayoutParams() instanceof sg5) || ((sg5) view.getLayoutParams()).f == 1) ? z32Var.b : 0);
                break;
            case 8:
                if (RecyclerView.U(view) == ((di7) obj).c.size() - 1) {
                    rect.bottom = cm.M(4.0f);
                    break;
                }
                break;
            case 9:
                super.d(rect, view, recyclerView, zn9Var);
                zu7 zu7Var = (zu7) obj;
                if (RecyclerView.U(view) == zu7Var.W1.size()) {
                    rect.bottom = zu7Var.f2;
                    break;
                }
                break;
            case 10:
                int U = RecyclerView.U(view);
                jj8 jj8Var = (jj8) obj;
                int i2 = jj8Var.f0;
                if (U >= i2) {
                    int i3 = jj8Var.j0;
                    if (U < i2 + i3) {
                        int i4 = U - i2;
                        int i5 = i4 / 3;
                        boolean z2 = i5 == 0;
                        boolean z3 = i5 == (i3 - 1) / 3;
                        int i6 = i4 % 3;
                        boolean z4 = i6 == 0;
                        boolean z5 = i6 == 2;
                        rect.top = z2 ? cm.M(8.0f) : 0;
                        rect.bottom = z3 ? cm.M(8.0f) : 0;
                        rect.left = z4 ? cm.M(10.0f) : 0;
                        rect.right = z5 ? cm.M(10.0f) : 0;
                        break;
                    }
                }
                break;
            case 11:
                super.d(rect, view, recyclerView, zn9Var);
                nja njaVar = (nja) obj;
                if (RecyclerView.U(view) == njaVar.X1.size()) {
                    rect.bottom = njaVar.j2;
                    break;
                }
                break;
            default:
                super.d(rect, view, recyclerView, zn9Var);
                tuc tucVar = (tuc) obj;
                if (RecyclerView.U(view) == tucVar.Z1.size()) {
                    rect.bottom = tucVar.j2;
                    break;
                }
                break;
        }
    }
}
