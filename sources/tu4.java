// default package

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class tu4 extends ArrayAdapter {
    public final /* synthetic */ zu4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tu4(zu4 zu4Var, Context context) {
        super(context, 0);
        this.a = zu4Var;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        zu4 zu4Var = this.a;
        yu4 yu4Var = zu4Var.q;
        MenuItem menuItem = (MenuItem) getItem(i);
        int width = zu4Var.I.getWidth();
        if (view != null) {
            int i2 = yu4Var.b;
            bv4.e(view, menuItem, yu4Var.e.Q.j != null);
        } else {
            bv4 bv4Var = yu4Var.e.Q;
            Context context = yu4Var.d;
            nu4 nu4Var = bv4.p;
            view = bv4Var.b(context, menuItem, true, false, false);
            int i3 = yu4Var.c;
            view.setPadding(i3, 0, i3, 0);
        }
        view.setMinimumWidth(width);
        return view;
    }
}
