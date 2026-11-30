// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class r96 extends BaseAdapter {
    public int a = -1;
    public final /* synthetic */ s96 b;

    public r96(s96 s96Var) {
        this.b = s96Var;
        a();
    }

    public final void a() {
        l47 l47Var = this.b.c;
        p47 p47Var = l47Var.v;
        if (p47Var != null) {
            l47Var.i();
            ArrayList arrayList = l47Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((p47) arrayList.get(i)) == p47Var) {
                    this.a = i;
                    return;
                }
            }
        }
        this.a = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final p47 getItem(int i) {
        l47 l47Var = this.b.c;
        l47Var.i();
        ArrayList arrayList = l47Var.j;
        int i2 = this.a;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (p47) arrayList.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        l47 l47Var = this.b.c;
        l47Var.i();
        int size = l47Var.j.size();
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
        ((h57) view).a(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
