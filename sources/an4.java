// default package

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class an4 extends ArrayAdapter {
    public final /* synthetic */ gn4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public an4(gn4 gn4Var, Context context) {
        super(context, 0);
        this.a = gn4Var;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        gn4 gn4Var = this.a;
        fn4 fn4Var = gn4Var.q;
        MenuItem menuItem = (MenuItem) getItem(i);
        int width = gn4Var.I.getWidth();
        if (view != null) {
            int i2 = fn4Var.b;
            in4.e(view, menuItem, fn4Var.e.Q.j != null);
        } else {
            in4 in4Var = fn4Var.e.Q;
            Context context = fn4Var.d;
            vm4 vm4Var = in4.p;
            view = in4Var.b(context, menuItem, true, false, false);
            int i3 = fn4Var.c;
            view.setPadding(i3, 0, i3, 0);
        }
        view.setMinimumWidth(width);
        return view;
    }
}
