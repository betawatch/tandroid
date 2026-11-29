// default package

import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class c63 extends BaseAdapter implements Filterable {
    public boolean a;
    public boolean b;
    public Cursor c;
    public int d;
    public a63 e;
    public b63 f;
    public d63 h;

    public abstract void a(View view, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.c;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                a63 a63Var = this.e;
                if (a63Var != null) {
                    cursor2.unregisterContentObserver(a63Var);
                }
                b63 b63Var = this.f;
                if (b63Var != null) {
                    cursor2.unregisterDataSetObserver(b63Var);
                }
            }
            this.c = cursor;
            if (cursor != null) {
                a63 a63Var2 = this.e;
                if (a63Var2 != null) {
                    cursor.registerContentObserver(a63Var2);
                }
                b63 b63Var2 = this.f;
                if (b63Var2 != null) {
                    cursor.registerDataSetObserver(b63Var2);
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
            gib gibVar = (gib) this;
            view = gibVar.s.inflate(gibVar.r, viewGroup, false);
        }
        a(view, this.c);
        return view;
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        d63 d63Var = this.h;
        if (d63Var != null) {
            return d63Var;
        }
        d63 d63Var2 = new d63();
        d63Var2.a = this;
        this.h = d63Var2;
        return d63Var2;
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
            okb.g("this should only be called when the cursor is valid");
            return null;
        }
        if (!this.c.moveToPosition(i)) {
            okb.g(mk9.k(i, "couldn't move cursor to position "));
            return null;
        }
        if (view == null) {
            gib gibVar = (gib) this;
            view = gibVar.s.inflate(gibVar.n, viewGroup, false);
            view.setTag(new fib(view));
            ((ImageView) view.findViewById(R.id.edit_query)).setImageResource(gibVar.F);
        }
        a(view, this.c);
        return view;
    }
}
