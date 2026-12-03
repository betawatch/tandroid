// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class kb6 extends BaseAdapter {
    public int a = -1;
    public final /* synthetic */ lb6 b;

    public kb6(lb6 lb6Var) {
        this.b = lb6Var;
        a();
    }

    public final void a() {
        e67 e67Var = this.b.c;
        i67 i67Var = e67Var.v;
        if (i67Var != null) {
            e67Var.i();
            ArrayList arrayList = e67Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((i67) arrayList.get(i)) == i67Var) {
                    this.a = i;
                    return;
                }
            }
        }
        this.a = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final i67 getItem(int i) {
        e67 e67Var = this.b.c;
        e67Var.i();
        ArrayList arrayList = e67Var.j;
        int i2 = this.a;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (i67) arrayList.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        e67 e67Var = this.b.c;
        e67Var.i();
        int size = e67Var.j.size();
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
        ((a77) view).a(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
