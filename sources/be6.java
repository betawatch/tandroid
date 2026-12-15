// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class be6 extends BaseAdapter {
    public int a = -1;
    public final /* synthetic */ ce6 b;

    public be6(ce6 ce6Var) {
        this.b = ce6Var;
        a();
    }

    public final void a() {
        k87 k87Var = this.b.c;
        o87 o87Var = k87Var.v;
        if (o87Var != null) {
            k87Var.i();
            ArrayList arrayList = k87Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((o87) arrayList.get(i)) == o87Var) {
                    this.a = i;
                    return;
                }
            }
        }
        this.a = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final o87 getItem(int i) {
        k87 k87Var = this.b.c;
        k87Var.i();
        ArrayList arrayList = k87Var.j;
        int i2 = this.a;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (o87) arrayList.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        k87 k87Var = this.b.c;
        k87Var.i();
        int size = k87Var.j.size();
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
        ((g97) view).a(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
