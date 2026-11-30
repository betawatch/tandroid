// default package

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class gu extends x99 {
    public final /* synthetic */ mu a;

    public gu(mu muVar) {
        this.a = muVar;
    }

    @Override // x99
    public final void d(Rect rect, View view, RecyclerView recyclerView, ka9 ka9Var) {
        lu luVar = this.a.w;
        int i = 0;
        rect.bottom = 0;
        q57 q57Var = view instanceof cv ? (q57) luVar.b.get(((cv) view).O) : view instanceof xv ? (q57) luVar.b.get(((xv) view).M) : null;
        if (q57Var == null || q57Var.m == null) {
            return;
        }
        Point point = gl.q;
        float max = Math.max(point.x, point.y) * 0.5f;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= q57Var.m.length) {
                break;
            }
            i3 += (int) Math.ceil(r2[i2] * max);
            i2++;
        }
        int N = (gl.N(11.0f) * (q57Var.d - q57Var.c)) + i3;
        int size = luVar.a.size();
        while (true) {
            if (i < size) {
                q57 q57Var2 = (q57) luVar.a.get(i);
                byte b = q57Var2.c;
                byte b2 = q57Var.c;
                if (b == b2 && ((q57Var2.a != q57Var.a || q57Var2.b != q57Var.b || b != b2 || q57Var2.d != q57Var.d) && b == b2)) {
                    N = ck9.f(4.0f, (int) Math.ceil(max * q57Var2.f), N);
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
