// default package

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class tu extends zc9 {
    public final /* synthetic */ zu a;

    public tu(zu zuVar) {
        this.a = zuVar;
    }

    @Override // zc9
    public final void d(Rect rect, View view, RecyclerView recyclerView, md9 md9Var) {
        yu yuVar = this.a.w;
        int i = 0;
        rect.bottom = 0;
        m87 m87Var = view instanceof pv ? (m87) yuVar.b.get(((pv) view).O) : view instanceof kw ? (m87) yuVar.b.get(((kw) view).M) : null;
        if (m87Var == null || m87Var.m == null) {
            return;
        }
        Point point = pl.q;
        float max = Math.max(point.x, point.y) * 0.5f;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= m87Var.m.length) {
                break;
            }
            i3 += (int) Math.ceil(r2[i2] * max);
            i2++;
        }
        int N = (pl.N(11.0f) * (m87Var.d - m87Var.c)) + i3;
        int size = yuVar.a.size();
        while (true) {
            if (i < size) {
                m87 m87Var2 = (m87) yuVar.a.get(i);
                byte b = m87Var2.c;
                byte b2 = m87Var.c;
                if (b == b2 && ((m87Var2.a != m87Var.a || m87Var2.b != m87Var.b || b != b2 || m87Var2.d != m87Var.d) && b == b2)) {
                    N = ep9.f(4.0f, (int) Math.ceil(max * m87Var2.f), N);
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
