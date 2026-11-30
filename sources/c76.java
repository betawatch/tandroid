// default package

import android.view.View;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class c76 {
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
        int b;
        int size = this.k.size();
        View view2 = null;
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (int i2 = 0; i2 < size; i2++) {
            View view3 = ((ub9) this.k.get(i2)).a;
            gb9 gb9Var = (gb9) view3.getLayoutParams();
            if (view3 != view && !gb9Var.a.j() && (b = (gb9Var.b() - this.d) * this.e) >= 0 && b < i) {
                view2 = view3;
                if (b == 0) {
                    break;
                } else {
                    i = b;
                }
            }
        }
        if (view2 == null) {
            this.d = -1;
        } else {
            this.d = ((gb9) view2.getLayoutParams()).b();
        }
    }

    public final boolean b(rb9 rb9Var) {
        int i = this.d;
        return i >= 0 && i < rb9Var.b();
    }

    public final View c(xh2 xh2Var) {
        List list = this.k;
        if (list == null) {
            View view = xh2Var.k(this.d, Long.MAX_VALUE).a;
            this.d += this.e;
            return view;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            View view2 = ((ub9) this.k.get(i)).a;
            gb9 gb9Var = (gb9) view2.getLayoutParams();
            if (!gb9Var.a.j() && this.d == gb9Var.b()) {
                a(view2);
                return view2;
            }
        }
        return null;
    }
}
