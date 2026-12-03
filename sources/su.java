// default package

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class su extends yc9 {
    public final /* synthetic */ yu a;

    public su(yu yuVar) {
        this.a = yuVar;
    }

    @Override // yc9
    public final void d(Rect rect, View view, RecyclerView recyclerView, ld9 ld9Var) {
        xu xuVar = this.a.w;
        int i = 0;
        rect.bottom = 0;
        k87 k87Var = view instanceof ov ? (k87) xuVar.b.get(((ov) view).O) : view instanceof jw ? (k87) xuVar.b.get(((jw) view).M) : null;
        if (k87Var == null || k87Var.m == null) {
            return;
        }
        Point point = ol.q;
        float max = Math.max(point.x, point.y) * 0.5f;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= k87Var.m.length) {
                break;
            }
            i3 += (int) Math.ceil(r2[i2] * max);
            i2++;
        }
        int N = (ol.N(11.0f) * (k87Var.d - k87Var.c)) + i3;
        int size = xuVar.a.size();
        while (true) {
            if (i < size) {
                k87 k87Var2 = (k87) xuVar.a.get(i);
                byte b = k87Var2.c;
                byte b2 = k87Var.c;
                if (b == b2 && ((k87Var2.a != k87Var.a || k87Var2.b != k87Var.b || b != b2 || k87Var2.d != k87Var.d) && b == b2)) {
                    N = cn9.f(4.0f, (int) Math.ceil(max * k87Var2.f), N);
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
