// default package

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class gv extends ga9 {
    public final /* synthetic */ mv a;

    public gv(mv mvVar) {
        this.a = mvVar;
    }

    @Override // ga9
    public final void d(Rect rect, View view, RecyclerView recyclerView, ua9 ua9Var) {
        lv lvVar = this.a.w;
        int i = 0;
        rect.bottom = 0;
        k67 k67Var = view instanceof cw ? (k67) lvVar.b.get(((cw) view).O) : view instanceof xw ? (k67) lvVar.b.get(((xw) view).M) : null;
        if (k67Var == null || k67Var.m == null) {
            return;
        }
        Point point = hm.q;
        float max = Math.max(point.x, point.y) * 0.5f;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= k67Var.m.length) {
                break;
            }
            i3 += (int) Math.ceil(r2[i2] * max);
            i2++;
        }
        int M = (hm.M(11.0f) * (k67Var.d - k67Var.c)) + i3;
        int size = lvVar.a.size();
        while (true) {
            if (i < size) {
                k67 k67Var2 = (k67) lvVar.a.get(i);
                byte b = k67Var2.c;
                byte b2 = k67Var.c;
                if (b == b2 && ((k67Var2.a != k67Var.a || k67Var2.b != k67Var.b || b != b2 || k67Var2.d != k67Var.d) && b == b2)) {
                    M = mk9.f(4.0f, (int) Math.ceil(max * k67Var2.f), M);
                    break;
                }
                i++;
            } else {
                break;
            }
        }
        rect.bottom = -M;
    }
}
