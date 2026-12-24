// default package

import android.view.View;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ac6 {
    public boolean a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public List k;
    public boolean l;

    public final void a(View view) {
        int a;
        int size = this.k.size();
        View view2 = null;
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (int i2 = 0; i2 < size; i2++) {
            View view3 = ((cj9) this.k.get(i2)).a;
            oi9 oi9Var = (oi9) view3.getLayoutParams();
            if (view3 != view && !oi9Var.a.j() && (a = (oi9Var.a() - this.d) * this.e) >= 0 && a < i) {
                view2 = view3;
                if (a == 0) {
                    break;
                } else {
                    i = a;
                }
            }
        }
        if (view2 == null) {
            this.d = -1;
        } else {
            this.d = ((oi9) view2.getLayoutParams()).a();
        }
    }

    public final boolean b(zi9 zi9Var) {
        int i = this.d;
        return i >= 0 && i < zi9Var.b();
    }

    public final View c(yj2 yj2Var) {
        List list = this.k;
        if (list == null) {
            View view = yj2Var.k(this.d, Long.MAX_VALUE).a;
            this.d += this.e;
            return view;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            View view2 = ((cj9) this.k.get(i)).a;
            oi9 oi9Var = (oi9) view2.getLayoutParams();
            if (!oi9Var.a.j() && this.d == oi9Var.a()) {
                a(view2);
                return view2;
            }
        }
        return null;
    }
}
