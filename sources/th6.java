// default package

import android.view.View;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class th6 {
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
            View view3 = ((qo9) this.k.get(i2)).a;
            co9 co9Var = (co9) view3.getLayoutParams();
            if (view3 != view && !co9Var.a.j() && (a = (co9Var.a() - this.d) * this.e) >= 0 && a < i) {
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
            this.d = ((co9) view2.getLayoutParams()).a();
        }
    }

    public final boolean b(no9 no9Var) {
        int i = this.d;
        return i >= 0 && i < no9Var.b();
    }

    public final View c(ul2 ul2Var) {
        List list = this.k;
        if (list == null) {
            View view = ul2Var.k(this.d, Long.MAX_VALUE).a;
            this.d += this.e;
            return view;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            View view2 = ((qo9) this.k.get(i)).a;
            co9 co9Var = (co9) view2.getLayoutParams();
            if (!co9Var.a.j() && this.d == co9Var.a()) {
                a(view2);
                return view2;
            }
        }
        return null;
    }
}
