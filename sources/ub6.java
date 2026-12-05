// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ub6 extends BaseAdapter {
    public int a = -1;
    public final /* synthetic */ vb6 b;

    public ub6(vb6 vb6Var) {
        this.b = vb6Var;
        a();
    }

    public final void a() {
        o67 o67Var = this.b.c;
        s67 s67Var = o67Var.v;
        if (s67Var != null) {
            o67Var.i();
            ArrayList arrayList = o67Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((s67) arrayList.get(i)) == s67Var) {
                    this.a = i;
                    return;
                }
            }
        }
        this.a = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final s67 getItem(int i) {
        o67 o67Var = this.b.c;
        o67Var.i();
        ArrayList arrayList = o67Var.j;
        int i2 = this.a;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (s67) arrayList.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        o67 o67Var = this.b.c;
        o67Var.i();
        int size = o67Var.j.size();
        return this.a < 0 ? size : size - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.b.b.inflate(R.layout.abc_list_menu_item_layout, viewGroup, false);
        }
        ((k77) view).a(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
