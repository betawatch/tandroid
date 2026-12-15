// default package

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class bq4 extends ArrayAdapter {
    public final /* synthetic */ hq4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bq4(hq4 hq4Var, Context context) {
        super(context, 0);
        this.a = hq4Var;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        hq4 hq4Var = this.a;
        gq4 gq4Var = hq4Var.q;
        MenuItem menuItem = (MenuItem) getItem(i);
        int width = hq4Var.I.getWidth();
        if (view != null) {
            int i2 = gq4Var.b;
            jq4.e(view, menuItem, gq4Var.e.Q.j != null);
        } else {
            jq4 jq4Var = gq4Var.e.Q;
            Context context = gq4Var.d;
            vp4 vp4Var = jq4.p;
            view = jq4Var.b(context, menuItem, true, false, false);
            int i3 = gq4Var.c;
            view.setPadding(i3, 0, i3, 0);
        }
        view.setMinimumWidth(width);
        return view;
    }
}
