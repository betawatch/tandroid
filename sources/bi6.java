// default package

import android.view.View;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class bi6 {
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
            View view3 = ((vp9) this.k.get(i2)).a;
            hp9 hp9Var = (hp9) view3.getLayoutParams();
            if (view3 != view && !hp9Var.a.j() && (a = (hp9Var.a() - this.d) * this.e) >= 0 && a < i) {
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
            this.d = ((hp9) view2.getLayoutParams()).a();
        }
    }

    public final boolean b(sp9 sp9Var) {
        int i = this.d;
        return i >= 0 && i < sp9Var.b();
    }

    public final View c(em2 em2Var) {
        List list = this.k;
        if (list == null) {
            View view = em2Var.k(this.d, Long.MAX_VALUE).a;
            this.d += this.e;
            return view;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            View view2 = ((vp9) this.k.get(i)).a;
            hp9 hp9Var = (hp9) view2.getLayoutParams();
            if (!hp9Var.a.j() && this.d == hp9Var.a()) {
                a(view2);
                return view2;
            }
        }
        return null;
    }
}
