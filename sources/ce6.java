// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ce6 extends BaseAdapter {
    public int a = -1;
    public final /* synthetic */ de6 b;

    public ce6(de6 de6Var) {
        this.b = de6Var;
        a();
    }

    public final void a() {
        l87 l87Var = this.b.c;
        p87 p87Var = l87Var.v;
        if (p87Var != null) {
            l87Var.i();
            ArrayList arrayList = l87Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((p87) arrayList.get(i)) == p87Var) {
                    this.a = i;
                    return;
                }
            }
        }
        this.a = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final p87 getItem(int i) {
        l87 l87Var = this.b.c;
        l87Var.i();
        ArrayList arrayList = l87Var.j;
        int i2 = this.a;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (p87) arrayList.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        l87 l87Var = this.b.c;
        l87Var.i();
        int size = l87Var.j.size();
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
        ((h97) view).a(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
