// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class js extends jf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ js(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // jf9
    public final void d(Rect rect, View view, RecyclerView recyclerView, wf9 wf9Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ns nsVar = (ns) obj;
                int b2 = recyclerView.U(view).b();
                if (b2 == 0) {
                    rect.left = am.M(18.0f);
                }
                if (b2 != nsVar.getAdapter().b() - 1) {
                    int b3 = nsVar.getAdapter().b();
                    if (b3 != 4) {
                        rect.right = am.M(24.0f);
                        break;
                    } else {
                        rect.right = ((nsVar.getWidth() - am.M(36.0f)) - (am.M(58.0f) * b3)) / (b3 - 1);
                        break;
                    }
                } else {
                    rect.right = am.M(18.0f);
                    break;
                }
            case 1:
                if (RecyclerView.S(view) == ((ArrayList) obj).size() - 1) {
                    rect.bottom = am.M(4.0f);
                    break;
                }
                break;
            case 2:
                kp3 kp3Var = (kp3) obj;
                if (kp3Var.G0 > 0.0f && RecyclerView.S(view) == 0) {
                    rect.bottom += (int) kp3Var.G0;
                    break;
                }
                break;
            case 3:
                rect.right = ((ty3) obj).e.C1(RecyclerView.S(view)) ? 0 : am.M(4.0f);
                rect.bottom = am.M(4.0f);
                break;
            case 4:
                boolean z = view instanceof v04;
                dx dxVar = ((w04) obj).m1;
                if (!z) {
                    dxVar.getClass();
                    if (RecyclerView.S(view) == 1) {
                        rect.top = am.M(14.0f);
                        break;
                    }
                } else {
                    rect.left = -dxVar.getPaddingLeft();
                    rect.right = -dxVar.getPaddingRight();
                    break;
                }
                break;
            case 5:
                y44 y44Var = (y44) obj;
                l34 l34Var = y44Var.Q;
                if (!(view instanceof bcb)) {
                    if (!(view instanceof ye9) && !(view instanceof q34)) {
                        if (view instanceof lf0) {
                            rect.bottom = am.M(12.0f);
                            break;
                        }
                    } else {
                        rect.left = -l34Var.getPaddingLeft();
                        rect.right = -l34Var.getPaddingRight();
                        if (view instanceof q34) {
                            rect.top = am.M(8.0f);
                            break;
                        }
                    }
                } else {
                    rect.left = am.M(5.0f);
                    rect.right = am.M(5.0f);
                    if (RecyclerView.S(view) + 1 > y44Var.S.F && !djc.h(y44Var.d1).p() && !y44Var.V0) {
                        rect.top = am.M(10.0f);
                        break;
                    }
                }
                break;
            case 6:
                if (RecyclerView.S(view) == ((nb7) obj).c.size() - 1) {
                    rect.bottom = am.M(4.0f);
                    break;
                }
                break;
            case 7:
                super.d(rect, view, recyclerView, wf9Var);
                co7 co7Var = (co7) obj;
                if (RecyclerView.S(view) == co7Var.T1.size()) {
                    rect.bottom = co7Var.c2;
                    break;
                }
                break;
            case 8:
                int S = RecyclerView.S(view);
                lb8 lb8Var = (lb8) obj;
                int i = lb8Var.c0;
                if (S >= i) {
                    int i2 = lb8Var.g0;
                    if (S < i + i2) {
                        int i3 = S - i;
                        int i4 = i3 / 3;
                        boolean z2 = i4 == 0;
                        boolean z3 = i4 == (i2 - 1) / 3;
                        int i5 = i3 % 3;
                        boolean z4 = i5 == 0;
                        boolean z5 = i5 == 2;
                        rect.top = z2 ? am.M(8.0f) : 0;
                        rect.bottom = z3 ? am.M(8.0f) : 0;
                        rect.left = z4 ? am.M(10.0f) : 0;
                        rect.right = z5 ? am.M(10.0f) : 0;
                        break;
                    }
                }
                break;
            case 9:
                super.d(rect, view, recyclerView, wf9Var);
                jaa jaaVar = (jaa) obj;
                if (RecyclerView.S(view) == jaaVar.U1.size()) {
                    rect.bottom = jaaVar.g2;
                    break;
                }
                break;
            default:
                super.d(rect, view, recyclerView, wf9Var);
                yjc yjcVar = (yjc) obj;
                if (RecyclerView.S(view) == yjcVar.W1.size()) {
                    rect.bottom = yjcVar.g2;
                    break;
                }
                break;
        }
    }
}
