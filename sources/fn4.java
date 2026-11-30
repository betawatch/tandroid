// default package

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class fn4 extends ArrayAdapter {
    public final /* synthetic */ ln4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fn4(ln4 ln4Var, Context context) {
        super(context, 0);
        this.a = ln4Var;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        ln4 ln4Var = this.a;
        kn4 kn4Var = ln4Var.q;
        MenuItem menuItem = (MenuItem) getItem(i);
        int width = ln4Var.I.getWidth();
        if (view != null) {
            int i2 = kn4Var.b;
            nn4.e(view, menuItem, kn4Var.e.Q.j != null);
        } else {
            nn4 nn4Var = kn4Var.e.Q;
            Context context = kn4Var.d;
            an4 an4Var = nn4.p;
            view = nn4Var.b(context, menuItem, true, false, false);
            int i3 = kn4Var.c;
            view.setPadding(i3, 0, i3, 0);
        }
        view.setMinimumWidth(width);
        return view;
    }
}
