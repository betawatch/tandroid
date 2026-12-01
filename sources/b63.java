// default package

import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class b63 extends BaseAdapter implements Filterable {
    public boolean a;
    public boolean b;
    public Cursor c;
    public int d;
    public z53 e;
    public a63 f;
    public c63 h;

    public abstract void a(View view, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.c;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                z53 z53Var = this.e;
                if (z53Var != null) {
                    cursor2.unregisterContentObserver(z53Var);
                }
                a63 a63Var = this.f;
                if (a63Var != null) {
                    cursor2.unregisterDataSetObserver(a63Var);
                }
            }
            this.c = cursor;
            if (cursor != null) {
                z53 z53Var2 = this.e;
                if (z53Var2 != null) {
                    cursor.registerContentObserver(z53Var2);
                }
                a63 a63Var2 = this.f;
                if (a63Var2 != null) {
                    cursor.registerDataSetObserver(a63Var2);
                }
                this.d = cursor.getColumnIndexOrThrow("_id");
                this.a = true;
                notifyDataSetChanged();
            } else {
                this.d = -1;
                this.a = false;
                notifyDataSetInvalidated();
            }
        }
        if (cursor2 != null) {
            cursor2.close();
        }
    }

    public abstract String c(Cursor cursor);

    @Override // android.widget.Adapter
    public final int getCount() {
        Cursor cursor;
        if (!this.a || (cursor = this.c) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        if (!this.a) {
            return null;
        }
        this.c.moveToPosition(i);
        if (view == null) {
            jkb jkbVar = (jkb) this;
            view = jkbVar.s.inflate(jkbVar.r, viewGroup, false);
        }
        a(view, this.c);
        return view;
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        c63 c63Var = this.h;
        if (c63Var != null) {
            return c63Var;
        }
        c63 c63Var2 = new c63();
        c63Var2.a = this;
        this.h = c63Var2;
        return c63Var2;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        Cursor cursor;
        if (!this.a || (cursor = this.c) == null) {
            return null;
        }
        cursor.moveToPosition(i);
        return this.c;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        Cursor cursor;
        if (this.a && (cursor = this.c) != null && cursor.moveToPosition(i)) {
            return this.c.getLong(this.d);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (!this.a) {
            rmb.g("this should only be called when the cursor is valid");
            return null;
        }
        if (!this.c.moveToPosition(i)) {
            rmb.g(nm9.j(i, "couldn't move cursor to position "));
            return null;
        }
        if (view == null) {
            jkb jkbVar = (jkb) this;
            view = jkbVar.s.inflate(jkbVar.n, viewGroup, false);
            view.setTag(new ikb(view));
            ((ImageView) view.findViewById(R.id.edit_query)).setImageResource(jkbVar.F);
        }
        a(view, this.c);
        return view;
    }
}
