// default package

import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class l73 extends BaseAdapter implements Filterable {
    public boolean a;
    public boolean b;
    public Cursor c;
    public int d;
    public j73 e;
    public k73 f;
    public m73 h;

    public abstract void a(View view, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.c;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                j73 j73Var = this.e;
                if (j73Var != null) {
                    cursor2.unregisterContentObserver(j73Var);
                }
                k73 k73Var = this.f;
                if (k73Var != null) {
                    cursor2.unregisterDataSetObserver(k73Var);
                }
            }
            this.c = cursor;
            if (cursor != null) {
                j73 j73Var2 = this.e;
                if (j73Var2 != null) {
                    cursor.registerContentObserver(j73Var2);
                }
                k73 k73Var2 = this.f;
                if (k73Var2 != null) {
                    cursor.registerDataSetObserver(k73Var2);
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
            trb trbVar = (trb) this;
            view = trbVar.s.inflate(trbVar.r, viewGroup, false);
        }
        a(view, this.c);
        return view;
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        m73 m73Var = this.h;
        if (m73Var != null) {
            return m73Var;
        }
        m73 m73Var2 = new m73();
        m73Var2.a = this;
        this.h = m73Var2;
        return m73Var2;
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
            cub.b("this should only be called when the cursor is valid");
            return null;
        }
        if (!this.c.moveToPosition(i)) {
            cub.b(nu9.k(i, "couldn't move cursor to position "));
            return null;
        }
        if (view == null) {
            trb trbVar = (trb) this;
            view = trbVar.s.inflate(trbVar.n, viewGroup, false);
            view.setTag(new srb(view));
            ((ImageView) view.findViewById(R.id.edit_query)).setImageResource(trbVar.F);
        }
        a(view, this.c);
        return view;
    }
}
