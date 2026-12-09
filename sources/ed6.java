// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ed6 extends BaseAdapter {
    public int a = -1;
    public final /* synthetic */ fd6 b;

    public ed6(fd6 fd6Var) {
        this.b = fd6Var;
        a();
    }

    public final void a() {
        y77 y77Var = this.b.c;
        c87 c87Var = y77Var.v;
        if (c87Var != null) {
            y77Var.i();
            ArrayList arrayList = y77Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((c87) arrayList.get(i)) == c87Var) {
                    this.a = i;
                    return;
                }
            }
        }
        this.a = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final c87 getItem(int i) {
        y77 y77Var = this.b.c;
        y77Var.i();
        ArrayList arrayList = y77Var.j;
        int i2 = this.a;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (c87) arrayList.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        y77 y77Var = this.b.c;
        y77Var.i();
        int size = y77Var.j.size();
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
        ((u87) view).a(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
