// default package

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class fw extends fp9 {
    public final /* synthetic */ lw a;

    public fw(lw lwVar) {
        this.a = lwVar;
    }

    @Override // fp9
    public final void d(Rect rect, View view, RecyclerView recyclerView, sp9 sp9Var) {
        kw kwVar = this.a.w;
        int i = 0;
        rect.bottom = 0;
        xh7 xh7Var = view instanceof bx ? (xh7) kwVar.b.get(((bx) view).R) : view instanceof wx ? (xh7) kwVar.b.get(((wx) view).P) : null;
        if (xh7Var == null || xh7Var.m == null) {
            return;
        }
        Point point = cn.q;
        float max = Math.max(point.x, point.y) * 0.5f;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= xh7Var.m.length) {
                break;
            }
            i3 += (int) Math.ceil(r2[i2] * max);
            i2++;
        }
        int N = (cn.N(11.0f) * (xh7Var.d - xh7Var.c)) + i3;
        int size = kwVar.a.size();
        while (true) {
            if (i < size) {
                xh7 xh7Var2 = (xh7) kwVar.a.get(i);
                byte b = xh7Var2.c;
                byte b2 = xh7Var.c;
                if (b == b2 && ((xh7Var2.a != xh7Var.a || xh7Var2.b != xh7Var.b || b != b2 || xh7Var2.d != xh7Var.d) && b == b2)) {
                    N = dg9.f(4.0f, (int) Math.ceil(max * xh7Var2.f), N);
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
