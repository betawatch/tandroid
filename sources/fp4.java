// default package

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class fp4 extends ArrayAdapter {
    public final /* synthetic */ lp4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fp4(lp4 lp4Var, Context context) {
        super(context, 0);
        this.a = lp4Var;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        lp4 lp4Var = this.a;
        kp4 kp4Var = lp4Var.q;
        MenuItem menuItem = (MenuItem) getItem(i);
        int width = lp4Var.I.getWidth();
        if (view != null) {
            int i2 = kp4Var.b;
            np4.e(view, menuItem, kp4Var.e.Q.j != null);
        } else {
            np4 np4Var = kp4Var.e.Q;
            Context context = kp4Var.d;
            ap4 ap4Var = np4.p;
            view = np4Var.b(context, menuItem, true, false, false);
            int i3 = kp4Var.c;
            view.setPadding(i3, 0, i3, 0);
        }
        view.setMinimumWidth(width);
        return view;
    }
}
