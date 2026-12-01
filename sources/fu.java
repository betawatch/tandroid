// default package

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class fu extends ic9 {
    public final /* synthetic */ lu a;

    public fu(lu luVar) {
        this.a = luVar;
    }

    @Override // ic9
    public final void d(Rect rect, View view, RecyclerView recyclerView, wc9 wc9Var) {
        ku kuVar = this.a.w;
        int i = 0;
        rect.bottom = 0;
        r77 r77Var = view instanceof bv ? (r77) kuVar.b.get(((bv) view).O) : view instanceof wv ? (r77) kuVar.b.get(((wv) view).M) : null;
        if (r77Var == null || r77Var.m == null) {
            return;
        }
        Point point = gl.q;
        float max = Math.max(point.x, point.y) * 0.5f;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= r77Var.m.length) {
                break;
            }
            i3 += (int) Math.ceil(r2[i2] * max);
            i2++;
        }
        int N = (gl.N(11.0f) * (r77Var.d - r77Var.c)) + i3;
        int size = kuVar.a.size();
        while (true) {
            if (i < size) {
                r77 r77Var2 = (r77) kuVar.a.get(i);
                byte b = r77Var2.c;
                byte b2 = r77Var.c;
                if (b == b2 && ((r77Var2.a != r77Var.a || r77Var2.b != r77Var.b || b != b2 || r77Var2.d != r77Var.d) && b == b2)) {
                    N = nm9.f(4.0f, (int) Math.ceil(max * r77Var2.f), N);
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
