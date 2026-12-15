// default package

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class dv extends pg9 {
    public final /* synthetic */ jv a;

    public dv(jv jvVar) {
        this.a = jvVar;
    }

    @Override // pg9
    public final void d(Rect rect, View view, RecyclerView recyclerView, ch9 ch9Var) {
        iv ivVar = this.a.w;
        int i = 0;
        rect.bottom = 0;
        ta7 ta7Var = view instanceof zv ? (ta7) ivVar.b.get(((zv) view).O) : view instanceof uw ? (ta7) ivVar.b.get(((uw) view).M) : null;
        if (ta7Var == null || ta7Var.m == null) {
            return;
        }
        Point point = bm.q;
        float max = Math.max(point.x, point.y) * 0.5f;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= ta7Var.m.length) {
                break;
            }
            i3 += (int) Math.ceil(r2[i2] * max);
            i2++;
        }
        int N = (bm.N(11.0f) * (ta7Var.d - ta7Var.c)) + i3;
        int size = ivVar.a.size();
        while (true) {
            if (i < size) {
                ta7 ta7Var2 = (ta7) ivVar.a.get(i);
                byte b = ta7Var2.c;
                byte b2 = ta7Var.c;
                if (b == b2 && ((ta7Var2.a != ta7Var.a || ta7Var2.b != ta7Var.b || b != b2 || ta7Var2.d != ta7Var.d) && b == b2)) {
                    N = qs9.f(4.0f, (int) Math.ceil(max * ta7Var2.f), N);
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
