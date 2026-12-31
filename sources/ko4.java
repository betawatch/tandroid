// default package

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ko4 extends ArrayAdapter {
    public final /* synthetic */ qo4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ko4(qo4 qo4Var, Context context) {
        super(context, 0);
        this.a = qo4Var;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        qo4 qo4Var = this.a;
        po4 po4Var = qo4Var.q;
        MenuItem menuItem = (MenuItem) getItem(i);
        int width = qo4Var.I.getWidth();
        if (view != null) {
            int i2 = po4Var.b;
            so4.e(view, menuItem, po4Var.e.Q.j != null);
        } else {
            so4 so4Var = po4Var.e.Q;
            Context context = po4Var.d;
            eo4 eo4Var = so4.p;
            view = so4Var.b(context, menuItem, true, false, false);
            int i3 = po4Var.c;
            view.setPadding(i3, 0, i3, 0);
        }
        view.setMinimumWidth(width);
        return view;
    }
}
