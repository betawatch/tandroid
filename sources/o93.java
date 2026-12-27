// default package

import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class o93 extends BaseAdapter implements Filterable {
    public boolean a;
    public boolean b;
    public Cursor c;
    public int d;
    public m93 e;
    public n93 f;
    public p93 h;

    public abstract void a(View view, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.c;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                m93 m93Var = this.e;
                if (m93Var != null) {
                    cursor2.unregisterContentObserver(m93Var);
                }
                n93 n93Var = this.f;
                if (n93Var != null) {
                    cursor2.unregisterDataSetObserver(n93Var);
                }
            }
            this.c = cursor;
            if (cursor != null) {
                m93 m93Var2 = this.e;
                if (m93Var2 != null) {
                    cursor.registerContentObserver(m93Var2);
                }
                n93 n93Var2 = this.f;
                if (n93Var2 != null) {
                    cursor.registerDataSetObserver(n93Var2);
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
            izb izbVar = (izb) this;
            view = izbVar.s.inflate(izbVar.r, viewGroup, false);
        }
        a(view, this.c);
        return view;
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        p93 p93Var = this.h;
        if (p93Var != null) {
            return p93Var;
        }
        p93 p93Var2 = new p93();
        p93Var2.a = this;
        this.h = p93Var2;
        return p93Var2;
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
            dld.b("this should only be called when the cursor is valid");
            return null;
        }
        if (!this.c.moveToPosition(i)) {
            dld.b(ayb.i(i, "couldn't move cursor to position "));
            return null;
        }
        if (view == null) {
            izb izbVar = (izb) this;
            view = izbVar.s.inflate(izbVar.n, viewGroup, false);
            view.setTag(new hzb(view));
            ((ImageView) view.findViewById(R.id.edit_query)).setImageResource(izbVar.I);
        }
        a(view, this.c);
        return view;
    }
}
