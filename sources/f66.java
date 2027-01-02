// default package

import android.view.View;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class f66 {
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
            View view3 = ((z89) this.k.get(i2)).a;
            l89 l89Var = (l89) view3.getLayoutParams();
            if (view3 != view && !l89Var.a.j() && (a = (l89Var.a() - this.d) * this.e) >= 0 && a < i) {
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
            this.d = ((l89) view2.getLayoutParams()).a();
        }
    }

    public final boolean b(w89 w89Var) {
        int i = this.d;
        return i >= 0 && i < w89Var.b();
    }

    public final View c(bh2 bh2Var) {
        List list = this.k;
        if (list == null) {
            View view = bh2Var.k(this.d, Long.MAX_VALUE).a;
            this.d += this.e;
            return view;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            View view2 = ((z89) this.k.get(i)).a;
            l89 l89Var = (l89) view2.getLayoutParams();
            if (!l89Var.a.j() && this.d == l89Var.a()) {
                a(view2);
                return view2;
            }
        }
        return null;
    }
}
