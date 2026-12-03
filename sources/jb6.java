// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class jb6 extends BaseAdapter {
    public int a = -1;
    public final /* synthetic */ kb6 b;

    public jb6(kb6 kb6Var) {
        this.b = kb6Var;
        a();
    }

    public final void a() {
        d67 d67Var = this.b.c;
        h67 h67Var = d67Var.v;
        if (h67Var != null) {
            d67Var.i();
            ArrayList arrayList = d67Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((h67) arrayList.get(i)) == h67Var) {
                    this.a = i;
                    return;
                }
            }
        }
        this.a = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final h67 getItem(int i) {
        d67 d67Var = this.b.c;
        d67Var.i();
        ArrayList arrayList = d67Var.j;
        int i2 = this.a;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (h67) arrayList.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        d67 d67Var = this.b.c;
        d67Var.i();
        int size = d67Var.j.size();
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
        ((z67) view).a(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
