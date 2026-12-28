// default package

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class pv extends uf9 {
    public final /* synthetic */ vv a;

    public pv(vv vvVar) {
        this.a = vvVar;
    }

    @Override // uf9
    public final void d(Rect rect, View view, RecyclerView recyclerView, hg9 hg9Var) {
        uv uvVar = this.a.w;
        int i = 0;
        rect.bottom = 0;
        oa7 oa7Var = view instanceof lw ? (oa7) uvVar.b.get(((lw) view).R) : view instanceof gx ? (oa7) uvVar.b.get(((gx) view).P) : null;
        if (oa7Var == null || oa7Var.m == null) {
            return;
        }
        Point point = nm.q;
        float max = Math.max(point.x, point.y) * 0.5f;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= oa7Var.m.length) {
                break;
            }
            i3 += (int) Math.ceil(r2[i2] * max);
            i2++;
        }
        int N = (nm.N(11.0f) * (oa7Var.d - oa7Var.c)) + i3;
        int size = uvVar.a.size();
        while (true) {
            if (i < size) {
                oa7 oa7Var2 = (oa7) uvVar.a.get(i);
                byte b = oa7Var2.c;
                byte b2 = oa7Var.c;
                if (b == b2 && ((oa7Var2.a != oa7Var.a || oa7Var2.b != oa7Var.b || b != b2 || oa7Var2.d != oa7Var.d) && b == b2)) {
                    N = g59.f(4.0f, (int) Math.ceil(max * oa7Var2.f), N);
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
