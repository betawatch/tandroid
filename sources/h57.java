// default package

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class h57 extends BaseAdapter {
    public final k57 a;
    public int b = -1;
    public boolean c;
    public final boolean d;
    public final LayoutInflater e;
    public final int f;

    public h57(k57 k57Var, LayoutInflater layoutInflater, boolean z, int i) {
        this.d = z;
        this.e = layoutInflater;
        this.a = k57Var;
        this.f = i;
        a();
    }

    public final void a() {
        k57 k57Var = this.a;
        o57 o57Var = k57Var.v;
        if (o57Var != null) {
            k57Var.i();
            ArrayList arrayList = k57Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((o57) arrayList.get(i)) == o57Var) {
                    this.b = i;
                    return;
                }
            }
        }
        this.b = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final o57 getItem(int i) {
        ArrayList l;
        boolean z = this.d;
        k57 k57Var = this.a;
        if (z) {
            k57Var.i();
            l = k57Var.j;
        } else {
            l = k57Var.l();
        }
        int i2 = this.b;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (o57) l.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList l;
        boolean z = this.d;
        k57 k57Var = this.a;
        if (z) {
            k57Var.i();
            l = k57Var.j;
        } else {
            l = k57Var.l();
        }
        return this.b < 0 ? l.size() : l.size() - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        boolean z = false;
        if (view == null) {
            view = this.e.inflate(this.f, viewGroup, false);
        }
        int i2 = getItem(i).b;
        int i3 = i - 1;
        int i4 = i3 >= 0 ? getItem(i3).b : i2;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.a.m() && i2 != i4) {
            z = true;
        }
        listMenuItemView.setGroupDividerEnabled(z);
        g67 g67Var = (g67) view;
        if (this.c) {
            listMenuItemView.setForceShowIcon(true);
        }
        g67Var.a(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
