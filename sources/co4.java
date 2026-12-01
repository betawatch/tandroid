// default package

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class co4 extends ArrayAdapter {
    public final /* synthetic */ io4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public co4(io4 io4Var, Context context) {
        super(context, 0);
        this.a = io4Var;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        io4 io4Var = this.a;
        ho4 ho4Var = io4Var.q;
        MenuItem menuItem = (MenuItem) getItem(i);
        int width = io4Var.I.getWidth();
        if (view != null) {
            int i2 = ho4Var.b;
            ko4.e(view, menuItem, ho4Var.e.Q.j != null);
        } else {
            ko4 ko4Var = ho4Var.e.Q;
            Context context = ho4Var.d;
            xn4 xn4Var = ko4.p;
            view = ko4Var.b(context, menuItem, true, false, false);
            int i3 = ho4Var.c;
            view.setPadding(i3, 0, i3, 0);
        }
        view.setMinimumWidth(width);
        return view;
    }
}
