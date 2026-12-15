// default package

import android.view.View;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class lb6 {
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
            View view3 = ((eh9) this.k.get(i2)).a;
            qg9 qg9Var = (qg9) view3.getLayoutParams();
            if (view3 != view && !qg9Var.a.j() && (b = (qg9Var.b() - this.d) * this.e) >= 0 && b < i) {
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
            this.d = ((qg9) view2.getLayoutParams()).b();
        }
    }

    public final boolean b(bh9 bh9Var) {
        int i = this.d;
        return i >= 0 && i < bh9Var.b();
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
            View view2 = ((eh9) this.k.get(i)).a;
            qg9 qg9Var = (qg9) view2.getLayoutParams();
            if (!qg9Var.a.j() && this.d == qg9Var.b()) {
                a(view2);
                return view2;
            }
        }
        return null;
    }
}
