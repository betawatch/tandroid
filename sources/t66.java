// default package

import android.view.View;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class t66 {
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
            View view3 = ((xa9) this.k.get(i2)).a;
            ja9 ja9Var = (ja9) view3.getLayoutParams();
            if (view3 != view && !ja9Var.a.j() && (b = (ja9Var.b() - this.d) * this.e) >= 0 && b < i) {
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
            this.d = ((ja9) view2.getLayoutParams()).b();
        }
    }

    public final boolean b(ua9 ua9Var) {
        int i = this.d;
        return i >= 0 && i < ua9Var.b();
    }

    public final View c(vi2 vi2Var) {
        List list = this.k;
        if (list == null) {
            View view = vi2Var.k(this.d, Long.MAX_VALUE).a;
            this.d += this.e;
            return view;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            View view2 = ((xa9) this.k.get(i)).a;
            ja9 ja9Var = (ja9) view2.getLayoutParams();
            if (!ja9Var.a.j() && this.d == ja9Var.b()) {
                a(view2);
                return view2;
            }
        }
        return null;
    }
}
