// default package

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class dw extends zo9 {
    public final /* synthetic */ jw a;

    public dw(jw jwVar) {
        this.a = jwVar;
    }

    @Override // zo9
    public final void d(Rect rect, View view, RecyclerView recyclerView, mp9 mp9Var) {
        iw iwVar = this.a.w;
        int i = 0;
        rect.bottom = 0;
        nh7 nh7Var = view instanceof zw ? (nh7) iwVar.b.get(((zw) view).R) : view instanceof ux ? (nh7) iwVar.b.get(((ux) view).P) : null;
        if (nh7Var == null || nh7Var.m == null) {
            return;
        }
        Point point = an.q;
        float max = Math.max(point.x, point.y) * 0.5f;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= nh7Var.m.length) {
                break;
            }
            i3 += (int) Math.ceil(r2[i2] * max);
            i2++;
        }
        int N = (an.N(11.0f) * (nh7Var.d - nh7Var.c)) + i3;
        int size = iwVar.a.size();
        while (true) {
            if (i < size) {
                nh7 nh7Var2 = (nh7) iwVar.a.get(i);
                byte b = nh7Var2.c;
                byte b2 = nh7Var.c;
                if (b == b2 && ((nh7Var2.a != nh7Var.a || nh7Var2.b != nh7Var.b || b != b2 || nh7Var2.d != nh7Var.d) && b == b2)) {
                    N = de9.f(4.0f, (int) Math.ceil(max * nh7Var2.f), N);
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
