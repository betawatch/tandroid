// default package

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ut4 extends ArrayAdapter {
    public final /* synthetic */ au4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ut4(au4 au4Var, Context context) {
        super(context, 0);
        this.a = au4Var;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        au4 au4Var = this.a;
        zt4 zt4Var = au4Var.q;
        MenuItem menuItem = (MenuItem) getItem(i);
        int width = au4Var.I.getWidth();
        if (view != null) {
            int i2 = zt4Var.b;
            cu4.e(view, menuItem, zt4Var.e.Q.j != null);
        } else {
            cu4 cu4Var = zt4Var.e.Q;
            Context context = zt4Var.d;
            ot4 ot4Var = cu4.p;
            view = cu4Var.b(context, menuItem, true, false, false);
            int i3 = zt4Var.c;
            view.setPadding(i3, 0, i3, 0);
        }
        view.setMinimumWidth(width);
        return view;
    }
}
