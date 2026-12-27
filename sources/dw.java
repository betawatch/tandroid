// default package

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class dw extends ao9 {
    public final /* synthetic */ jw a;

    public dw(jw jwVar) {
        this.a = jwVar;
    }

    @Override // ao9
    public final void d(Rect rect, View view, RecyclerView recyclerView, no9 no9Var) {
        iw iwVar = this.a.w;
        int i = 0;
        rect.bottom = 0;
        zg7 zg7Var = view instanceof zw ? (zg7) iwVar.b.get(((zw) view).R) : view instanceof ux ? (zg7) iwVar.b.get(((ux) view).P) : null;
        if (zg7Var == null || zg7Var.m == null) {
            return;
        }
        Point point = an.q;
        float max = Math.max(point.x, point.y) * 0.5f;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= zg7Var.m.length) {
                break;
            }
            i3 += (int) Math.ceil(r2[i2] * max);
            i2++;
        }
        int N = (an.N(11.0f) * (zg7Var.d - zg7Var.c)) + i3;
        int size = iwVar.a.size();
        while (true) {
            if (i < size) {
                zg7 zg7Var2 = (zg7) iwVar.a.get(i);
                byte b = zg7Var2.c;
                byte b2 = zg7Var.c;
                if (b == b2 && ((zg7Var2.a != zg7Var.a || zg7Var2.b != zg7Var.b || b != b2 || zg7Var2.d != zg7Var.d) && b == b2)) {
                    N = dd9.f(4.0f, (int) Math.ceil(max * zg7Var2.f), N);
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
