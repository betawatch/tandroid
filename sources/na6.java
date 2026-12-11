// default package

import android.view.View;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class na6 {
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
            View view3 = ((zf9) this.k.get(i2)).a;
            lf9 lf9Var = (lf9) view3.getLayoutParams();
            if (view3 != view && !lf9Var.a.j() && (b = (lf9Var.b() - this.d) * this.e) >= 0 && b < i) {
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
            this.d = ((lf9) view2.getLayoutParams()).b();
        }
    }

    public final boolean b(wf9 wf9Var) {
        int i = this.d;
        return i >= 0 && i < wf9Var.b();
    }

    public final View c(mj2 mj2Var) {
        List list = this.k;
        if (list == null) {
            View view = mj2Var.k(this.d, Long.MAX_VALUE).a;
            this.d += this.e;
            return view;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            View view2 = ((zf9) this.k.get(i)).a;
            lf9 lf9Var = (lf9) view2.getLayoutParams();
            if (!lf9Var.a.j() && this.d == lf9Var.b()) {
                a(view2);
                return view2;
            }
        }
        return null;
    }
}
