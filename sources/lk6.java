// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class lk6 extends BaseAdapter {
    public int a = -1;
    public final /* synthetic */ mk6 b;

    public lk6(mk6 mk6Var) {
        this.b = mk6Var;
        a();
    }

    public final void a() {
        hf7 hf7Var = this.b.c;
        lf7 lf7Var = hf7Var.v;
        if (lf7Var != null) {
            hf7Var.i();
            ArrayList arrayList = hf7Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((lf7) arrayList.get(i)) == lf7Var) {
                    this.a = i;
                    return;
                }
            }
        }
        this.a = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final lf7 getItem(int i) {
        hf7 hf7Var = this.b.c;
        hf7Var.i();
        ArrayList arrayList = hf7Var.j;
        int i2 = this.a;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (lf7) arrayList.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        hf7 hf7Var = this.b.c;
        hf7Var.i();
        int size = hf7Var.j.size();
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
        ((dg7) view).a(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
