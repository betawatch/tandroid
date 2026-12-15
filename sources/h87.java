// default package

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class h87 extends BaseAdapter {
    public final k87 a;
    public int b = -1;
    public boolean c;
    public final boolean d;
    public final LayoutInflater e;
    public final int f;

    public h87(k87 k87Var, LayoutInflater layoutInflater, boolean z, int i) {
        this.d = z;
        this.e = layoutInflater;
        this.a = k87Var;
        this.f = i;
        a();
    }

    public final void a() {
        k87 k87Var = this.a;
        o87 o87Var = k87Var.v;
        if (o87Var != null) {
            k87Var.i();
            ArrayList arrayList = k87Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((o87) arrayList.get(i)) == o87Var) {
                    this.b = i;
                    return;
                }
            }
        }
        this.b = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final o87 getItem(int i) {
        ArrayList l;
        boolean z = this.d;
        k87 k87Var = this.a;
        if (z) {
            k87Var.i();
            l = k87Var.j;
        } else {
            l = k87Var.l();
        }
        int i2 = this.b;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (o87) l.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList l;
        boolean z = this.d;
        k87 k87Var = this.a;
        if (z) {
            k87Var.i();
            l = k87Var.j;
        } else {
            l = k87Var.l();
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
        g97 g97Var = (g97) view;
        if (this.c) {
            listMenuItemView.setForceShowIcon(true);
        }
        g97Var.a(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
