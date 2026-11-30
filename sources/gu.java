// default package

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class gu extends db9 {
    public final /* synthetic */ mu a;

    public gu(mu muVar) {
        this.a = muVar;
    }

    @Override // db9
    public final void d(Rect rect, View view, RecyclerView recyclerView, rb9 rb9Var) {
        lu luVar = this.a.w;
        int i = 0;
        rect.bottom = 0;
        s67 s67Var = view instanceof cv ? (s67) luVar.b.get(((cv) view).O) : view instanceof xv ? (s67) luVar.b.get(((xv) view).M) : null;
        if (s67Var == null || s67Var.m == null) {
            return;
        }
        Point point = hl.q;
        float max = Math.max(point.x, point.y) * 0.5f;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= s67Var.m.length) {
                break;
            }
            i3 += (int) Math.ceil(r2[i2] * max);
            i2++;
        }
        int N = (hl.N(11.0f) * (s67Var.d - s67Var.c)) + i3;
        int size = luVar.a.size();
        while (true) {
            if (i < size) {
                s67 s67Var2 = (s67) luVar.a.get(i);
                byte b = s67Var2.c;
                byte b2 = s67Var.c;
                if (b == b2 && ((s67Var2.a != s67Var.a || s67Var2.b != s67Var.b || b != b2 || s67Var2.d != s67Var.d) && b == b2)) {
                    N = jl9.f(4.0f, (int) Math.ceil(max * s67Var2.f), N);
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
