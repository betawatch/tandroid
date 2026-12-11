// default package

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class lp4 extends ArrayAdapter {
    public final /* synthetic */ rp4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lp4(rp4 rp4Var, Context context) {
        super(context, 0);
        this.a = rp4Var;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        rp4 rp4Var = this.a;
        qp4 qp4Var = rp4Var.q;
        MenuItem menuItem = (MenuItem) getItem(i);
        int width = rp4Var.I.getWidth();
        if (view != null) {
            int i2 = qp4Var.b;
            tp4.e(view, menuItem, qp4Var.e.Q.j != null);
        } else {
            tp4 tp4Var = qp4Var.e.Q;
            Context context = qp4Var.d;
            fp4 fp4Var = tp4.p;
            view = tp4Var.b(context, menuItem, true, false, false);
            int i3 = qp4Var.c;
            view.setPadding(i3, 0, i3, 0);
        }
        view.setMinimumWidth(width);
        return view;
    }
}
