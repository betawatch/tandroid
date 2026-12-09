// default package

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class np4 extends ArrayAdapter {
    public final /* synthetic */ tp4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public np4(tp4 tp4Var, Context context) {
        super(context, 0);
        this.a = tp4Var;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        tp4 tp4Var = this.a;
        sp4 sp4Var = tp4Var.q;
        MenuItem menuItem = (MenuItem) getItem(i);
        int width = tp4Var.I.getWidth();
        if (view != null) {
            int i2 = sp4Var.b;
            vp4.e(view, menuItem, sp4Var.e.Q.j != null);
        } else {
            vp4 vp4Var = sp4Var.e.Q;
            Context context = sp4Var.d;
            hp4 hp4Var = vp4.p;
            view = vp4Var.b(context, menuItem, true, false, false);
            int i3 = sp4Var.c;
            view.setPadding(i3, 0, i3, 0);
        }
        view.setMinimumWidth(width);
        return view;
    }
}
