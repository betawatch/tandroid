// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ee6 extends BaseAdapter {
    public int a = -1;
    public final /* synthetic */ fe6 b;

    public ee6(fe6 fe6Var) {
        this.b = fe6Var;
        a();
    }

    public final void a() {
        n87 n87Var = this.b.c;
        r87 r87Var = n87Var.v;
        if (r87Var != null) {
            n87Var.i();
            ArrayList arrayList = n87Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((r87) arrayList.get(i)) == r87Var) {
                    this.a = i;
                    return;
                }
            }
        }
        this.a = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final r87 getItem(int i) {
        n87 n87Var = this.b.c;
        n87Var.i();
        ArrayList arrayList = n87Var.j;
        int i2 = this.a;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (r87) arrayList.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        n87 n87Var = this.b.c;
        n87Var.i();
        int size = n87Var.j.size();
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
        ((j97) view).a(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
