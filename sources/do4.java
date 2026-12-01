// default package

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class do4 extends ArrayAdapter {
    public final /* synthetic */ jo4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public do4(jo4 jo4Var, Context context) {
        super(context, 0);
        this.a = jo4Var;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        jo4 jo4Var = this.a;
        io4 io4Var = jo4Var.q;
        MenuItem menuItem = (MenuItem) getItem(i);
        int width = jo4Var.I.getWidth();
        if (view != null) {
            int i2 = io4Var.b;
            lo4.e(view, menuItem, io4Var.e.Q.j != null);
        } else {
            lo4 lo4Var = io4Var.e.Q;
            Context context = io4Var.d;
            yn4 yn4Var = lo4.p;
            view = lo4Var.b(context, menuItem, true, false, false);
            int i3 = io4Var.c;
            view.setPadding(i3, 0, i3, 0);
        }
        view.setMinimumWidth(width);
        return view;
    }
}
