// default package

import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class n93 extends BaseAdapter implements Filterable {
    public boolean a;
    public boolean b;
    public Cursor c;
    public int d;
    public l93 e;
    public m93 f;
    public o93 h;

    public abstract void a(View view, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.c;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                l93 l93Var = this.e;
                if (l93Var != null) {
                    cursor2.unregisterContentObserver(l93Var);
                }
                m93 m93Var = this.f;
                if (m93Var != null) {
                    cursor2.unregisterDataSetObserver(m93Var);
                }
            }
            this.c = cursor;
            if (cursor != null) {
                l93 l93Var2 = this.e;
                if (l93Var2 != null) {
                    cursor.registerContentObserver(l93Var2);
                }
                m93 m93Var2 = this.f;
                if (m93Var2 != null) {
                    cursor.registerDataSetObserver(m93Var2);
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
            byb bybVar = (byb) this;
            view = bybVar.s.inflate(bybVar.r, viewGroup, false);
        }
        a(view, this.c);
        return view;
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        o93 o93Var = this.h;
        if (o93Var != null) {
            return o93Var;
        }
        o93 o93Var2 = new o93();
        o93Var2.a = this;
        this.h = o93Var2;
        return o93Var2;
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
            ujd.b("this should only be called when the cursor is valid");
            return null;
        }
        if (!this.c.moveToPosition(i)) {
            ujd.b(uwb.i(i, "couldn't move cursor to position "));
            return null;
        }
        if (view == null) {
            byb bybVar = (byb) this;
            view = bybVar.s.inflate(bybVar.n, viewGroup, false);
            view.setTag(new ayb(view));
            ((ImageView) view.findViewById(R.id.edit_query)).setImageResource(bybVar.I);
        }
        a(view, this.c);
        return view;
    }
}
