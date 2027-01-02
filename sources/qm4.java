// default package

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qm4 extends ArrayAdapter {
    public final /* synthetic */ wm4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qm4(wm4 wm4Var, Context context) {
        super(context, 0);
        this.a = wm4Var;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        wm4 wm4Var = this.a;
        vm4 vm4Var = wm4Var.q;
        MenuItem menuItem = (MenuItem) getItem(i);
        int width = wm4Var.I.getWidth();
        if (view != null) {
            int i2 = vm4Var.b;
            ym4.e(view, menuItem, vm4Var.e.Q.j != null);
        } else {
            ym4 ym4Var = vm4Var.e.Q;
            Context context = vm4Var.d;
            km4 km4Var = ym4.p;
            view = ym4Var.b(context, menuItem, true, false, false);
            int i3 = vm4Var.c;
            view.setPadding(i3, 0, i3, 0);
        }
        view.setMinimumWidth(width);
        return view;
    }
}
