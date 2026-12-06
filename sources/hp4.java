// default package

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class hp4 extends ArrayAdapter {
    public final /* synthetic */ np4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hp4(np4 np4Var, Context context) {
        super(context, 0);
        this.a = np4Var;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        np4 np4Var = this.a;
        mp4 mp4Var = np4Var.q;
        MenuItem menuItem = (MenuItem) getItem(i);
        int width = np4Var.I.getWidth();
        if (view != null) {
            int i2 = mp4Var.b;
            pp4.e(view, menuItem, mp4Var.e.Q.j != null);
        } else {
            pp4 pp4Var = mp4Var.e.Q;
            Context context = mp4Var.d;
            bp4 bp4Var = pp4.p;
            view = pp4Var.b(context, menuItem, true, false, false);
            int i3 = mp4Var.c;
            view.setPadding(i3, 0, i3, 0);
        }
        view.setMinimumWidth(width);
        return view;
    }
}
