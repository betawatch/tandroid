// default package

import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class b43 extends BaseAdapter implements Filterable {
    public boolean a;
    public boolean b;
    public Cursor c;
    public int d;
    public z33 e;
    public a43 f;
    public c43 h;

    public abstract void a(View view, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.c;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                z33 z33Var = this.e;
                if (z33Var != null) {
                    cursor2.unregisterContentObserver(z33Var);
                }
                a43 a43Var = this.f;
                if (a43Var != null) {
                    cursor2.unregisterDataSetObserver(a43Var);
                }
            }
            this.c = cursor;
            if (cursor != null) {
                z33 z33Var2 = this.e;
                if (z33Var2 != null) {
                    cursor.registerContentObserver(z33Var2);
                }
                a43 a43Var2 = this.f;
                if (a43Var2 != null) {
                    cursor.registerDataSetObserver(a43Var2);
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
            zcb zcbVar = (zcb) this;
            view = zcbVar.s.inflate(zcbVar.r, viewGroup, false);
        }
        a(view, this.c);
        return view;
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        c43 c43Var = this.h;
        if (c43Var != null) {
            return c43Var;
        }
        c43 c43Var2 = new c43();
        c43Var2.a = this;
        this.h = c43Var2;
        return c43Var2;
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
            fce.b("this should only be called when the cursor is valid");
            return null;
        }
        if (!this.c.moveToPosition(i)) {
            fce.b(dja.j(i, "couldn't move cursor to position "));
            return null;
        }
        if (view == null) {
            zcb zcbVar = (zcb) this;
            view = zcbVar.s.inflate(zcbVar.n, viewGroup, false);
            view.setTag(new ycb(view));
            ((ImageView) view.findViewById(R.id.edit_query)).setImageResource(zcbVar.I);
        }
        a(view, this.c);
        return view;
    }
}
