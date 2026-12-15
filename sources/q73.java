// default package

import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class q73 extends BaseAdapter implements Filterable {
    public boolean a;
    public boolean b;
    public Cursor c;
    public int d;
    public o73 e;
    public p73 f;
    public r73 h;

    public abstract void a(View view, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.c;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                o73 o73Var = this.e;
                if (o73Var != null) {
                    cursor2.unregisterContentObserver(o73Var);
                }
                p73 p73Var = this.f;
                if (p73Var != null) {
                    cursor2.unregisterDataSetObserver(p73Var);
                }
            }
            this.c = cursor;
            if (cursor != null) {
                o73 o73Var2 = this.e;
                if (o73Var2 != null) {
                    cursor.registerContentObserver(o73Var2);
                }
                p73 p73Var2 = this.f;
                if (p73Var2 != null) {
                    cursor.registerDataSetObserver(p73Var2);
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
            hpb hpbVar = (hpb) this;
            view = hpbVar.s.inflate(hpbVar.r, viewGroup, false);
        }
        a(view, this.c);
        return view;
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        r73 r73Var = this.h;
        if (r73Var != null) {
            return r73Var;
        }
        r73 r73Var2 = new r73();
        r73Var2.a = this;
        this.h = r73Var2;
        return r73Var2;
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
            prb.b("this should only be called when the cursor is valid");
            return null;
        }
        if (!this.c.moveToPosition(i)) {
            prb.b(ps9.j(i, "couldn't move cursor to position "));
            return null;
        }
        if (view == null) {
            hpb hpbVar = (hpb) this;
            view = hpbVar.s.inflate(hpbVar.n, viewGroup, false);
            view.setTag(new gpb(view));
            ((ImageView) view.findViewById(R.id.edit_query)).setImageResource(hpbVar.F);
        }
        a(view, this.c);
        return view;
    }
}
