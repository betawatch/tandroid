// default package

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class pv extends mh9 {
    public final /* synthetic */ vv a;

    public pv(vv vvVar) {
        this.a = vvVar;
    }

    @Override // mh9
    public final void d(Rect rect, View view, RecyclerView recyclerView, zh9 zh9Var) {
        uv uvVar = this.a.w;
        int i = 0;
        rect.bottom = 0;
        ub7 ub7Var = view instanceof lw ? (ub7) uvVar.b.get(((lw) view).R) : view instanceof gx ? (ub7) uvVar.b.get(((gx) view).P) : null;
        if (ub7Var == null || ub7Var.m == null) {
            return;
        }
        Point point = nm.q;
        float max = Math.max(point.x, point.y) * 0.5f;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= ub7Var.m.length) {
                break;
            }
            i3 += (int) Math.ceil(r2[i2] * max);
            i2++;
        }
        int N = (nm.N(11.0f) * (ub7Var.d - ub7Var.c)) + i3;
        int size = uvVar.a.size();
        while (true) {
            if (i < size) {
                ub7 ub7Var2 = (ub7) uvVar.a.get(i);
                byte b = ub7Var2.c;
                byte b2 = ub7Var.c;
                if (b == b2 && ((ub7Var2.a != ub7Var.a || ub7Var2.b != ub7Var.b || b != b2 || ub7Var2.d != ub7Var.d) && b == b2)) {
                    N = y69.f(4.0f, (int) Math.ceil(max * ub7Var2.f), N);
                    break;
                }
                i++;
            } else {
                break;
            }
        }
        rect.bottom = -N;
    }
}
