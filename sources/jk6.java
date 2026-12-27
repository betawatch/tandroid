// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class jk6 extends BaseAdapter {
    public int a = -1;
    public final /* synthetic */ kk6 b;

    public jk6(kk6 kk6Var) {
        this.b = kk6Var;
        a();
    }

    public final void a() {
        te7 te7Var = this.b.c;
        xe7 xe7Var = te7Var.v;
        if (xe7Var != null) {
            te7Var.i();
            ArrayList arrayList = te7Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((xe7) arrayList.get(i)) == xe7Var) {
                    this.a = i;
                    return;
                }
            }
        }
        this.a = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final xe7 getItem(int i) {
        te7 te7Var = this.b.c;
        te7Var.i();
        ArrayList arrayList = te7Var.j;
        int i2 = this.a;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (xe7) arrayList.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        te7 te7Var = this.b.c;
        te7Var.i();
        int size = te7Var.j.size();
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
        ((pf7) view).a(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
