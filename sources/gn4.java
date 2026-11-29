// default package

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class gn4 extends ArrayAdapter {
    public final /* synthetic */ mn4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gn4(mn4 mn4Var, Context context) {
        super(context, 0);
        this.a = mn4Var;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        mn4 mn4Var = this.a;
        ln4 ln4Var = mn4Var.q;
        MenuItem menuItem = (MenuItem) getItem(i);
        int width = mn4Var.I.getWidth();
        if (view != null) {
            int i2 = ln4Var.b;
            on4.e(view, menuItem, ln4Var.e.Q.j != null);
        } else {
            on4 on4Var = ln4Var.e.Q;
            Context context = ln4Var.d;
            bn4 bn4Var = on4.p;
            view = on4Var.b(context, menuItem, true, false, false);
            int i3 = ln4Var.c;
            view.setPadding(i3, 0, i3, 0);
        }
        view.setMinimumWidth(width);
        return view;
    }
}
