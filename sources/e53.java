// default package

import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class e53 extends BaseAdapter implements Filterable {
    public boolean a;
    public boolean b;
    public Cursor c;
    public int d;
    public c53 e;
    public d53 f;
    public f53 h;

    public abstract void a(View view, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.c;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                c53 c53Var = this.e;
                if (c53Var != null) {
                    cursor2.unregisterContentObserver(c53Var);
                }
                d53 d53Var = this.f;
                if (d53Var != null) {
                    cursor2.unregisterDataSetObserver(d53Var);
                }
            }
            this.c = cursor;
            if (cursor != null) {
                c53 c53Var2 = this.e;
                if (c53Var2 != null) {
                    cursor.registerContentObserver(c53Var2);
                }
                d53 d53Var2 = this.f;
                if (d53Var2 != null) {
                    cursor.registerDataSetObserver(d53Var2);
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
            whb whbVar = (whb) this;
            view = whbVar.s.inflate(whbVar.r, viewGroup, false);
        }
        a(view, this.c);
        return view;
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        f53 f53Var = this.h;
        if (f53Var != null) {
            return f53Var;
        }
        f53 f53Var2 = new f53();
        f53Var2.a = this;
        this.h = f53Var2;
        return f53Var2;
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
            wtb.i("this should only be called when the cursor is valid");
            return null;
        }
        if (!this.c.moveToPosition(i)) {
            wtb.i(ck9.k(i, "couldn't move cursor to position "));
            return null;
        }
        if (view == null) {
            whb whbVar = (whb) this;
            view = whbVar.s.inflate(whbVar.n, viewGroup, false);
            view.setTag(new vhb(view));
            ((ImageView) view.findViewById(R.id.edit_query)).setImageResource(whbVar.F);
        }
        a(view, this.c);
        return view;
    }
}
