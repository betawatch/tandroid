// default package

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class fv extends mn9 {
    public final /* synthetic */ lv a;

    public fv(lv lvVar) {
        this.a = lvVar;
    }

    @Override // mn9
    public final void d(Rect rect, View view, RecyclerView recyclerView, zn9 zn9Var) {
        kv kvVar = this.a.w;
        int i = 0;
        rect.bottom = 0;
        mg7 mg7Var = view instanceof bw ? (mg7) kvVar.b.get(((bw) view).R) : view instanceof ww ? (mg7) kvVar.b.get(((ww) view).P) : null;
        if (mg7Var == null || mg7Var.m == null) {
            return;
        }
        Point point = cm.q;
        float max = Math.max(point.x, point.y) * 0.5f;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= mg7Var.m.length) {
                break;
            }
            i3 += (int) Math.ceil(r2[i2] * max);
            i2++;
        }
        int N = (cm.N(11.0f) * (mg7Var.d - mg7Var.c)) + i3;
        int size = kvVar.a.size();
        while (true) {
            if (i < size) {
                mg7 mg7Var2 = (mg7) kvVar.a.get(i);
                byte b = mg7Var2.c;
                byte b2 = mg7Var.c;
                if (b == b2 && ((mg7Var2.a != mg7Var.a || mg7Var2.b != mg7Var.b || b != b2 || mg7Var2.d != mg7Var.d) && b == b2)) {
                    N = le9.g(4.0f, (int) Math.ceil(max * mg7Var2.f), N);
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
