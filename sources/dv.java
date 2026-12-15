// default package

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class dv extends rg9 {
    public final /* synthetic */ jv a;

    public dv(jv jvVar) {
        this.a = jvVar;
    }

    @Override // rg9
    public final void d(Rect rect, View view, RecyclerView recyclerView, eh9 eh9Var) {
        iv ivVar = this.a.w;
        int i = 0;
        rect.bottom = 0;
        va7 va7Var = view instanceof zv ? (va7) ivVar.b.get(((zv) view).O) : view instanceof uw ? (va7) ivVar.b.get(((uw) view).M) : null;
        if (va7Var == null || va7Var.m == null) {
            return;
        }
        Point point = bm.q;
        float max = Math.max(point.x, point.y) * 0.5f;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= va7Var.m.length) {
                break;
            }
            i3 += (int) Math.ceil(r2[i2] * max);
            i2++;
        }
        int N = (bm.N(11.0f) * (va7Var.d - va7Var.c)) + i3;
        int size = ivVar.a.size();
        while (true) {
            if (i < size) {
                va7 va7Var2 = (va7) ivVar.a.get(i);
                byte b = va7Var2.c;
                byte b2 = va7Var.c;
                if (b == b2 && ((va7Var2.a != va7Var.a || va7Var2.b != va7Var.b || b != b2 || va7Var2.d != va7Var.d) && b == b2)) {
                    N = ss9.f(4.0f, (int) Math.ceil(max * va7Var2.f), N);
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
