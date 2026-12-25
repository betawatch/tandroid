// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class pk6 extends BaseAdapter {
    public int a = -1;
    public final /* synthetic */ qk6 b;

    public pk6(qk6 qk6Var) {
        this.b = qk6Var;
        a();
    }

    public final void a() {
        bf7 bf7Var = this.b.c;
        ff7 ff7Var = bf7Var.v;
        if (ff7Var != null) {
            bf7Var.i();
            ArrayList arrayList = bf7Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((ff7) arrayList.get(i)) == ff7Var) {
                    this.a = i;
                    return;
                }
            }
        }
        this.a = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ff7 getItem(int i) {
        bf7 bf7Var = this.b.c;
        bf7Var.i();
        ArrayList arrayList = bf7Var.j;
        int i2 = this.a;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (ff7) arrayList.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        bf7 bf7Var = this.b.c;
        bf7Var.i();
        int size = bf7Var.j.size();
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
        ((xf7) view).a(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
