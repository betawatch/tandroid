// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ij6 extends BaseAdapter {
    public int a = -1;
    public final /* synthetic */ jj6 b;

    public ij6(jj6 jj6Var) {
        this.b = jj6Var;
        a();
    }

    public final void a() {
        de7 de7Var = this.b.c;
        he7 he7Var = de7Var.v;
        if (he7Var != null) {
            de7Var.i();
            ArrayList arrayList = de7Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((he7) arrayList.get(i)) == he7Var) {
                    this.a = i;
                    return;
                }
            }
        }
        this.a = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final he7 getItem(int i) {
        de7 de7Var = this.b.c;
        de7Var.i();
        ArrayList arrayList = de7Var.j;
        int i2 = this.a;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (he7) arrayList.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        de7 de7Var = this.b.c;
        de7Var.i();
        int size = de7Var.j.size();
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
        ((ze7) view).a(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
