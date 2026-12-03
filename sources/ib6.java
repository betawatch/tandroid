// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ib6 extends BaseAdapter {
    public int a = -1;
    public final /* synthetic */ jb6 b;

    public ib6(jb6 jb6Var) {
        this.b = jb6Var;
        a();
    }

    public final void a() {
        c67 c67Var = this.b.c;
        g67 g67Var = c67Var.v;
        if (g67Var != null) {
            c67Var.i();
            ArrayList arrayList = c67Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((g67) arrayList.get(i)) == g67Var) {
                    this.a = i;
                    return;
                }
            }
        }
        this.a = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final g67 getItem(int i) {
        c67 c67Var = this.b.c;
        c67Var.i();
        ArrayList arrayList = c67Var.j;
        int i2 = this.a;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (g67) arrayList.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        c67 c67Var = this.b.c;
        c67Var.i();
        int size = c67Var.j.size();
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
        ((y67) view).a(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
