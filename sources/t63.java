// default package

import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class t63 extends BaseAdapter implements Filterable {
    public boolean a;
    public boolean b;
    public Cursor c;
    public int d;
    public r63 e;
    public s63 f;
    public u63 h;

    public abstract void a(View view, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.c;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                r63 r63Var = this.e;
                if (r63Var != null) {
                    cursor2.unregisterContentObserver(r63Var);
                }
                s63 s63Var = this.f;
                if (s63Var != null) {
                    cursor2.unregisterDataSetObserver(s63Var);
                }
            }
            this.c = cursor;
            if (cursor != null) {
                r63 r63Var2 = this.e;
                if (r63Var2 != null) {
                    cursor.registerContentObserver(r63Var2);
                }
                s63 s63Var2 = this.f;
                if (s63Var2 != null) {
                    cursor.registerDataSetObserver(s63Var2);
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
            spb spbVar = (spb) this;
            view = spbVar.s.inflate(spbVar.r, viewGroup, false);
        }
        a(view, this.c);
        return view;
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        u63 u63Var = this.h;
        if (u63Var != null) {
            return u63Var;
        }
        u63 u63Var2 = new u63();
        u63Var2.a = this;
        this.h = u63Var2;
        return u63Var2;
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
            rfe.b("this should only be called when the cursor is valid");
            return null;
        }
        if (!this.c.moveToPosition(i)) {
            rfe.b(mob.j(i, "couldn't move cursor to position "));
            return null;
        }
        if (view == null) {
            spb spbVar = (spb) this;
            view = spbVar.s.inflate(spbVar.n, viewGroup, false);
            view.setTag(new rpb(view));
            ((ImageView) view.findViewById(R.id.edit_query)).setImageResource(spbVar.I);
        }
        a(view, this.c);
        return view;
    }
}
