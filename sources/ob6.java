// default package

import android.view.View;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ob6 {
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
            View view3 = ((hh9) this.k.get(i2)).a;
            tg9 tg9Var = (tg9) view3.getLayoutParams();
            if (view3 != view && !tg9Var.a.j() && (b = (tg9Var.b() - this.d) * this.e) >= 0 && b < i) {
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
            this.d = ((tg9) view2.getLayoutParams()).b();
        }
    }

    public final boolean b(eh9 eh9Var) {
        int i = this.d;
        return i >= 0 && i < eh9Var.b();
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
            View view2 = ((hh9) this.k.get(i)).a;
            tg9 tg9Var = (tg9) view2.getLayoutParams();
            if (!tg9Var.a.j() && this.d == tg9Var.b()) {
                a(view2);
                return view2;
            }
        }
        return null;
    }
}
