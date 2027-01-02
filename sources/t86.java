// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class t86 extends BaseAdapter {
    public int a = -1;
    public final /* synthetic */ u86 b;

    public t86(u86 u86Var) {
        this.b = u86Var;
        a();
    }

    public final void a() {
        f37 f37Var = this.b.c;
        j37 j37Var = f37Var.v;
        if (j37Var != null) {
            f37Var.i();
            ArrayList arrayList = f37Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((j37) arrayList.get(i)) == j37Var) {
                    this.a = i;
                    return;
                }
            }
        }
        this.a = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final j37 getItem(int i) {
        f37 f37Var = this.b.c;
        f37Var.i();
        ArrayList arrayList = f37Var.j;
        int i2 = this.a;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (j37) arrayList.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        f37 f37Var = this.b.c;
        f37Var.i();
        int size = f37Var.j.size();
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
        ((b47) view).a(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
