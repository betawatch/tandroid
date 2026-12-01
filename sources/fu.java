// default package

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class fu extends hc9 {
    public final /* synthetic */ lu a;

    public fu(lu luVar) {
        this.a = luVar;
    }

    @Override // hc9
    public final void d(Rect rect, View view, RecyclerView recyclerView, vc9 vc9Var) {
        ku kuVar = this.a.w;
        int i = 0;
        rect.bottom = 0;
        s77 s77Var = view instanceof bv ? (s77) kuVar.b.get(((bv) view).O) : view instanceof wv ? (s77) kuVar.b.get(((wv) view).M) : null;
        if (s77Var == null || s77Var.m == null) {
            return;
        }
        Point point = gl.q;
        float max = Math.max(point.x, point.y) * 0.5f;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= s77Var.m.length) {
                break;
            }
            i3 += (int) Math.ceil(r2[i2] * max);
            i2++;
        }
        int N = (gl.N(11.0f) * (s77Var.d - s77Var.c)) + i3;
        int size = kuVar.a.size();
        while (true) {
            if (i < size) {
                s77 s77Var2 = (s77) kuVar.a.get(i);
                byte b = s77Var2.c;
                byte b2 = s77Var.c;
                if (b == b2 && ((s77Var2.a != s77Var.a || s77Var2.b != s77Var.b || b != b2 || s77Var2.d != s77Var.d) && b == b2)) {
                    N = mm9.f(4.0f, (int) Math.ceil(max * s77Var2.f), N);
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
