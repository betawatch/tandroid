// default package

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class cv extends jf9 {
    public final /* synthetic */ iv a;

    public cv(iv ivVar) {
        this.a = ivVar;
    }

    @Override // jf9
    public final void d(Rect rect, View view, RecyclerView recyclerView, wf9 wf9Var) {
        hv hvVar = this.a.w;
        int i = 0;
        rect.bottom = 0;
        u97 u97Var = view instanceof yv ? (u97) hvVar.b.get(((yv) view).O) : view instanceof tw ? (u97) hvVar.b.get(((tw) view).M) : null;
        if (u97Var == null || u97Var.m == null) {
            return;
        }
        Point point = am.q;
        float max = Math.max(point.x, point.y) * 0.5f;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= u97Var.m.length) {
                break;
            }
            i3 += (int) Math.ceil(r2[i2] * max);
            i2++;
        }
        int N = (am.N(11.0f) * (u97Var.d - u97Var.c)) + i3;
        int size = hvVar.a.size();
        while (true) {
            if (i < size) {
                u97 u97Var2 = (u97) hvVar.a.get(i);
                byte b = u97Var2.c;
                byte b2 = u97Var.c;
                if (b == b2 && ((u97Var2.a != u97Var.a || u97Var2.b != u97Var.b || b != b2 || u97Var2.d != u97Var.d) && b == b2)) {
                    N = gp9.f(4.0f, (int) Math.ceil(max * u97Var2.f), N);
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
