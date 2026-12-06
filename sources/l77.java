// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class l77 extends cu3 {
    public final byte E;
    public x67 F;
    public y67 G;
    public final byte y;

    public l77(Context context, boolean z) {
        super(context, z);
        if (1 == k77.a(context.getResources().getConfiguration())) {
            this.y = (byte) 21;
            this.E = (byte) 22;
        } else {
            this.y = (byte) 22;
            this.E = (byte) 21;
        }
    }

    @Override // cu3, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        r67 r67Var;
        int i;
        int pointToPosition;
        int i2;
        if (this.F != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                i = headerViewListAdapter.getHeadersCount();
                r67Var = (r67) headerViewListAdapter.getWrappedAdapter();
            } else {
                r67Var = (r67) adapter;
                i = 0;
            }
            y67 item = (motionEvent.getAction() == 10 || (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i2 = pointToPosition - i) < 0 || i2 >= r67Var.getCount()) ? null : r67Var.getItem(i2);
            y67 y67Var = this.G;
            if (y67Var != item) {
                u67 u67Var = r67Var.a;
                if (y67Var != null) {
                    this.F.e(u67Var, y67Var);
                }
                this.G = item;
                if (item != null) {
                    this.F.n(u67Var, item);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null) {
            if (i == this.y) {
                if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                    performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
                }
                return true;
            }
            if (i == this.E) {
                setSelection(-1);
                ListAdapter adapter = getAdapter();
                (adapter instanceof HeaderViewListAdapter ? (r67) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (r67) adapter).a.c(false);
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    public void setHoverListener(x67 x67Var) {
        this.F = x67Var;
    }

    @Override // cu3, android.widget.AbsListView
    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
