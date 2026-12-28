// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ge6 extends BaseAdapter {
    public int a = -1;
    public final /* synthetic */ he6 b;

    public ge6(he6 he6Var) {
        this.b = he6Var;
        a();
    }

    public final void a() {
        j87 j87Var = this.b.c;
        n87 n87Var = j87Var.v;
        if (n87Var != null) {
            j87Var.i();
            ArrayList arrayList = j87Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((n87) arrayList.get(i)) == n87Var) {
                    this.a = i;
                    return;
                }
            }
        }
        this.a = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final n87 getItem(int i) {
        j87 j87Var = this.b.c;
        j87Var.i();
        ArrayList arrayList = j87Var.j;
        int i2 = this.a;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (n87) arrayList.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        j87 j87Var = this.b.c;
        j87Var.i();
        int size = j87Var.j.size();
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
        ((f97) view).a(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
