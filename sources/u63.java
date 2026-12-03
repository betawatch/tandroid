// default package

import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class u63 extends BaseAdapter implements Filterable {
    public boolean a;
    public boolean b;
    public Cursor c;
    public int d;
    public s63 e;
    public t63 f;
    public v63 h;

    public abstract void a(View view, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.c;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                s63 s63Var = this.e;
                if (s63Var != null) {
                    cursor2.unregisterContentObserver(s63Var);
                }
                t63 t63Var = this.f;
                if (t63Var != null) {
                    cursor2.unregisterDataSetObserver(t63Var);
                }
            }
            this.c = cursor;
            if (cursor != null) {
                s63 s63Var2 = this.e;
                if (s63Var2 != null) {
                    cursor.registerContentObserver(s63Var2);
                }
                t63 t63Var2 = this.f;
                if (t63Var2 != null) {
                    cursor.registerDataSetObserver(t63Var2);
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
            blb blbVar = (blb) this;
            view = blbVar.s.inflate(blbVar.r, viewGroup, false);
        }
        a(view, this.c);
        return view;
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        v63 v63Var = this.h;
        if (v63Var != null) {
            return v63Var;
        }
        v63 v63Var2 = new v63();
        v63Var2.a = this;
        this.h = v63Var2;
        return v63Var2;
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
            jnb.g("this should only be called when the cursor is valid");
            return null;
        }
        if (!this.c.moveToPosition(i)) {
            jnb.g(cn9.k(i, "couldn't move cursor to position "));
            return null;
        }
        if (view == null) {
            blb blbVar = (blb) this;
            view = blbVar.s.inflate(blbVar.n, viewGroup, false);
            view.setTag(new alb(view));
            ((ImageView) view.findViewById(R.id.edit_query)).setImageResource(blbVar.F);
        }
        a(view, this.c);
        return view;
    }
}
