// default package

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class su4 extends ArrayAdapter {
    public final /* synthetic */ yu4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public su4(yu4 yu4Var, Context context) {
        super(context, 0);
        this.a = yu4Var;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        yu4 yu4Var = this.a;
        xu4 xu4Var = yu4Var.q;
        MenuItem menuItem = (MenuItem) getItem(i);
        int width = yu4Var.I.getWidth();
        if (view != null) {
            int i2 = xu4Var.b;
            av4.e(view, menuItem, xu4Var.e.Q.j != null);
        } else {
            av4 av4Var = xu4Var.e.Q;
            Context context = xu4Var.d;
            mu4 mu4Var = av4.p;
            view = av4Var.b(context, menuItem, true, false, false);
            int i3 = xu4Var.c;
            view.setPadding(i3, 0, i3, 0);
        }
        view.setMinimumWidth(width);
        return view;
    }
}
