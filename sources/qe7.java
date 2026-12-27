// default package

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class qe7 extends BaseAdapter {
    public final te7 a;
    public int b = -1;
    public boolean c;
    public final boolean d;
    public final LayoutInflater e;
    public final int f;

    public qe7(te7 te7Var, LayoutInflater layoutInflater, boolean z, int i) {
        this.d = z;
        this.e = layoutInflater;
        this.a = te7Var;
        this.f = i;
        a();
    }

    public final void a() {
        te7 te7Var = this.a;
        xe7 xe7Var = te7Var.v;
        if (xe7Var != null) {
            te7Var.i();
            ArrayList arrayList = te7Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((xe7) arrayList.get(i)) == xe7Var) {
                    this.b = i;
                    return;
                }
            }
        }
        this.b = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final xe7 getItem(int i) {
        ArrayList l;
        boolean z = this.d;
        te7 te7Var = this.a;
        if (z) {
            te7Var.i();
            l = te7Var.j;
        } else {
            l = te7Var.l();
        }
        int i2 = this.b;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (xe7) l.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList l;
        boolean z = this.d;
        te7 te7Var = this.a;
        if (z) {
            te7Var.i();
            l = te7Var.j;
        } else {
            l = te7Var.l();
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
        pf7 pf7Var = (pf7) view;
        if (this.c) {
            listMenuItemView.setForceShowIcon(true);
        }
        pf7Var.a(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
