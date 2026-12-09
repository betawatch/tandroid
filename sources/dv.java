// default package

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class dv extends sf9 {
    public final /* synthetic */ jv a;

    public dv(jv jvVar) {
        this.a = jvVar;
    }

    @Override // sf9
    public final void d(Rect rect, View view, RecyclerView recyclerView, fg9 fg9Var) {
        iv ivVar = this.a.w;
        int i = 0;
        rect.bottom = 0;
        ha7 ha7Var = view instanceof zv ? (ha7) ivVar.b.get(((zv) view).O) : view instanceof uw ? (ha7) ivVar.b.get(((uw) view).M) : null;
        if (ha7Var == null || ha7Var.m == null) {
            return;
        }
        Point point = bm.q;
        float max = Math.max(point.x, point.y) * 0.5f;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= ha7Var.m.length) {
                break;
            }
            i3 += (int) Math.ceil(r2[i2] * max);
            i2++;
        }
        int N = (bm.N(11.0f) * (ha7Var.d - ha7Var.c)) + i3;
        int size = ivVar.a.size();
        while (true) {
            if (i < size) {
                ha7 ha7Var2 = (ha7) ivVar.a.get(i);
                byte b = ha7Var2.c;
                byte b2 = ha7Var.c;
                if (b == b2 && ((ha7Var2.a != ha7Var.a || ha7Var2.b != ha7Var.b || b != b2 || ha7Var2.d != ha7Var.d) && b == b2)) {
                    N = op9.f(4.0f, (int) Math.ceil(max * ha7Var2.f), N);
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
