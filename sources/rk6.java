// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class rk6 extends BaseAdapter {
    public int a = -1;
    public final /* synthetic */ sk6 b;

    public rk6(sk6 sk6Var) {
        this.b = sk6Var;
        a();
    }

    public final void a() {
        qf7 qf7Var = this.b.c;
        uf7 uf7Var = qf7Var.v;
        if (uf7Var != null) {
            qf7Var.i();
            ArrayList arrayList = qf7Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((uf7) arrayList.get(i)) == uf7Var) {
                    this.a = i;
                    return;
                }
            }
        }
        this.a = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final uf7 getItem(int i) {
        qf7 qf7Var = this.b.c;
        qf7Var.i();
        ArrayList arrayList = qf7Var.j;
        int i2 = this.a;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (uf7) arrayList.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        qf7 qf7Var = this.b.c;
        qf7Var.i();
        int size = qf7Var.j.size();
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
        ((mg7) view).a(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
