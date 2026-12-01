// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class pa6 extends BaseAdapter {
    public int a = -1;
    public final /* synthetic */ qa6 b;

    public pa6(qa6 qa6Var) {
        this.b = qa6Var;
        a();
    }

    public final void a() {
        j57 j57Var = this.b.c;
        n57 n57Var = j57Var.v;
        if (n57Var != null) {
            j57Var.i();
            ArrayList arrayList = j57Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((n57) arrayList.get(i)) == n57Var) {
                    this.a = i;
                    return;
                }
            }
        }
        this.a = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final n57 getItem(int i) {
        j57 j57Var = this.b.c;
        j57Var.i();
        ArrayList arrayList = j57Var.j;
        int i2 = this.a;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (n57) arrayList.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        j57 j57Var = this.b.c;
        j57Var.i();
        int size = j57Var.j.size();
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
        ((f67) view).a(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
