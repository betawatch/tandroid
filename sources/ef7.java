// default package

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ef7 extends BaseAdapter {
    public final hf7 a;
    public int b = -1;
    public boolean c;
    public final boolean d;
    public final LayoutInflater e;
    public final int f;

    public ef7(hf7 hf7Var, LayoutInflater layoutInflater, boolean z, int i) {
        this.d = z;
        this.e = layoutInflater;
        this.a = hf7Var;
        this.f = i;
        a();
    }

    public final void a() {
        hf7 hf7Var = this.a;
        lf7 lf7Var = hf7Var.v;
        if (lf7Var != null) {
            hf7Var.i();
            ArrayList arrayList = hf7Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((lf7) arrayList.get(i)) == lf7Var) {
                    this.b = i;
                    return;
                }
            }
        }
        this.b = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final lf7 getItem(int i) {
        ArrayList l;
        boolean z = this.d;
        hf7 hf7Var = this.a;
        if (z) {
            hf7Var.i();
            l = hf7Var.j;
        } else {
            l = hf7Var.l();
        }
        int i2 = this.b;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (lf7) l.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList l;
        boolean z = this.d;
        hf7 hf7Var = this.a;
        if (z) {
            hf7Var.i();
            l = hf7Var.j;
        } else {
            l = hf7Var.l();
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
        dg7 dg7Var = (dg7) view;
        if (this.c) {
            listMenuItemView.setForceShowIcon(true);
        }
        dg7Var.a(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
