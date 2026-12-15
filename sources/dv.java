// default package

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class dv extends og9 {
    public final /* synthetic */ jv a;

    public dv(jv jvVar) {
        this.a = jvVar;
    }

    @Override // og9
    public final void d(Rect rect, View view, RecyclerView recyclerView, bh9 bh9Var) {
        iv ivVar = this.a.w;
        int i = 0;
        rect.bottom = 0;
        sa7 sa7Var = view instanceof zv ? (sa7) ivVar.b.get(((zv) view).O) : view instanceof uw ? (sa7) ivVar.b.get(((uw) view).M) : null;
        if (sa7Var == null || sa7Var.m == null) {
            return;
        }
        Point point = bm.q;
        float max = Math.max(point.x, point.y) * 0.5f;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= sa7Var.m.length) {
                break;
            }
            i3 += (int) Math.ceil(r2[i2] * max);
            i2++;
        }
        int N = (bm.N(11.0f) * (sa7Var.d - sa7Var.c)) + i3;
        int size = ivVar.a.size();
        while (true) {
            if (i < size) {
                sa7 sa7Var2 = (sa7) ivVar.a.get(i);
                byte b = sa7Var2.c;
                byte b2 = sa7Var.c;
                if (b == b2 && ((sa7Var2.a != sa7Var.a || sa7Var2.b != sa7Var.b || b != b2 || sa7Var2.d != sa7Var.d) && b == b2)) {
                    N = ps9.f(4.0f, (int) Math.ceil(max * sa7Var2.f), N);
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
