// default package

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class m97 extends BaseAdapter {
    public final p97 a;
    public int b = -1;
    public boolean c;
    public final boolean d;
    public final LayoutInflater e;
    public final int f;

    public m97(p97 p97Var, LayoutInflater layoutInflater, boolean z, int i) {
        this.d = z;
        this.e = layoutInflater;
        this.a = p97Var;
        this.f = i;
        a();
    }

    public final void a() {
        p97 p97Var = this.a;
        t97 t97Var = p97Var.v;
        if (t97Var != null) {
            p97Var.i();
            ArrayList arrayList = p97Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((t97) arrayList.get(i)) == t97Var) {
                    this.b = i;
                    return;
                }
            }
        }
        this.b = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final t97 getItem(int i) {
        ArrayList l;
        boolean z = this.d;
        p97 p97Var = this.a;
        if (z) {
            p97Var.i();
            l = p97Var.j;
        } else {
            l = p97Var.l();
        }
        int i2 = this.b;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (t97) l.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList l;
        boolean z = this.d;
        p97 p97Var = this.a;
        if (z) {
            p97Var.i();
            l = p97Var.j;
        } else {
            l = p97Var.l();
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
        la7 la7Var = (la7) view;
        if (this.c) {
            listMenuItemView.setForceShowIcon(true);
        }
        la7Var.a(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
