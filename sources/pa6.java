// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class pa6 extends BaseAdapter {
    public int a = -1;
    public final /* synthetic */ qa6 b;

    public pa6(qa6 qa6Var) {
        this.b = qa6Var;
        a();
    }

    public final void a() {
        k57 k57Var = this.b.c;
        o57 o57Var = k57Var.v;
        if (o57Var != null) {
            k57Var.i();
            ArrayList arrayList = k57Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((o57) arrayList.get(i)) == o57Var) {
                    this.a = i;
                    return;
                }
            }
        }
        this.a = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final o57 getItem(int i) {
        k57 k57Var = this.b.c;
        k57Var.i();
        ArrayList arrayList = k57Var.j;
        int i2 = this.a;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (o57) arrayList.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        k57 k57Var = this.b.c;
        k57Var.i();
        int size = k57Var.j.size();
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
        ((g67) view).a(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
