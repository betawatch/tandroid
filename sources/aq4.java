// default package

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class aq4 extends ArrayAdapter {
    public final /* synthetic */ gq4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aq4(gq4 gq4Var, Context context) {
        super(context, 0);
        this.a = gq4Var;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        gq4 gq4Var = this.a;
        fq4 fq4Var = gq4Var.q;
        MenuItem menuItem = (MenuItem) getItem(i);
        int width = gq4Var.I.getWidth();
        if (view != null) {
            int i2 = fq4Var.b;
            iq4.e(view, menuItem, fq4Var.e.Q.j != null);
        } else {
            iq4 iq4Var = fq4Var.e.Q;
            Context context = fq4Var.d;
            up4 up4Var = iq4.p;
            view = iq4Var.b(context, menuItem, true, false, false);
            int i3 = fq4Var.c;
            view.setPadding(i3, 0, i3, 0);
        }
        view.setMinimumWidth(width);
        return view;
    }
}
