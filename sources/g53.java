// default package

import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class g53 extends BaseAdapter implements Filterable {
    public boolean a;
    public boolean b;
    public Cursor c;
    public int d;
    public e53 e;
    public f53 f;
    public h53 h;

    public abstract void a(View view, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.c;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                e53 e53Var = this.e;
                if (e53Var != null) {
                    cursor2.unregisterContentObserver(e53Var);
                }
                f53 f53Var = this.f;
                if (f53Var != null) {
                    cursor2.unregisterDataSetObserver(f53Var);
                }
            }
            this.c = cursor;
            if (cursor != null) {
                e53 e53Var2 = this.e;
                if (e53Var2 != null) {
                    cursor.registerContentObserver(e53Var2);
                }
                f53 f53Var2 = this.f;
                if (f53Var2 != null) {
                    cursor.registerDataSetObserver(f53Var2);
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
            djb djbVar = (djb) this;
            view = djbVar.s.inflate(djbVar.r, viewGroup, false);
        }
        a(view, this.c);
        return view;
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        h53 h53Var = this.h;
        if (h53Var != null) {
            return h53Var;
        }
        h53 h53Var2 = new h53();
        h53Var2.a = this;
        this.h = h53Var2;
        return h53Var2;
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
            llb.g("this should only be called when the cursor is valid");
            return null;
        }
        if (!this.c.moveToPosition(i)) {
            llb.g(jl9.j(i, "couldn't move cursor to position "));
            return null;
        }
        if (view == null) {
            djb djbVar = (djb) this;
            view = djbVar.s.inflate(djbVar.n, viewGroup, false);
            view.setTag(new cjb(view));
            ((ImageView) view.findViewById(R.id.edit_query)).setImageResource(djbVar.F);
        }
        a(view, this.c);
        return view;
    }
}
