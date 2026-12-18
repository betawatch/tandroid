// default package

import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class t83 extends BaseAdapter implements Filterable {
    public boolean a;
    public boolean b;
    public Cursor c;
    public int d;
    public r83 e;
    public s83 f;
    public u83 h;

    public abstract void a(View view, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.c;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                r83 r83Var = this.e;
                if (r83Var != null) {
                    cursor2.unregisterContentObserver(r83Var);
                }
                s83 s83Var = this.f;
                if (s83Var != null) {
                    cursor2.unregisterDataSetObserver(s83Var);
                }
            }
            this.c = cursor;
            if (cursor != null) {
                r83 r83Var2 = this.e;
                if (r83Var2 != null) {
                    cursor.registerContentObserver(r83Var2);
                }
                s83 s83Var2 = this.f;
                if (s83Var2 != null) {
                    cursor.registerDataSetObserver(s83Var2);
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
            mxb mxbVar = (mxb) this;
            view = mxbVar.s.inflate(mxbVar.r, viewGroup, false);
        }
        a(view, this.c);
        return view;
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        u83 u83Var = this.h;
        if (u83Var != null) {
            return u83Var;
        }
        u83 u83Var2 = new u83();
        u83Var2.a = this;
        this.h = u83Var2;
        return u83Var2;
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
            wzb.b("this should only be called when the cursor is valid");
            return null;
        }
        if (!this.c.moveToPosition(i)) {
            wzb.b(le9.l(i, "couldn't move cursor to position "));
            return null;
        }
        if (view == null) {
            mxb mxbVar = (mxb) this;
            view = mxbVar.s.inflate(mxbVar.n, viewGroup, false);
            view.setTag(new lxb(view));
            ((ImageView) view.findViewById(R.id.edit_query)).setImageResource(mxbVar.I);
        }
        a(view, this.c);
        return view;
    }
}
