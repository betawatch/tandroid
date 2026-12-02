// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class u67 extends wt3 {
    public final byte E;
    public g67 F;
    public h67 G;
    public final byte y;

    public u67(Context context, boolean z) {
        super(context, z);
        if (1 == t67.a(context.getResources().getConfiguration())) {
            this.y = (byte) 21;
            this.E = (byte) 22;
        } else {
            this.y = (byte) 22;
            this.E = (byte) 21;
        }
    }

    @Override // wt3, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        a67 a67Var;
        int i;
        int pointToPosition;
        int i2;
        if (this.F != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                i = headerViewListAdapter.getHeadersCount();
                a67Var = (a67) headerViewListAdapter.getWrappedAdapter();
            } else {
                a67Var = (a67) adapter;
                i = 0;
            }
            h67 item = (motionEvent.getAction() == 10 || (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i2 = pointToPosition - i) < 0 || i2 >= a67Var.getCount()) ? null : a67Var.getItem(i2);
            h67 h67Var = this.G;
            if (h67Var != item) {
                d67 d67Var = a67Var.a;
                if (h67Var != null) {
                    this.F.g(d67Var, h67Var);
                }
                this.G = item;
                if (item != null) {
                    this.F.o(d67Var, item);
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
                (adapter instanceof HeaderViewListAdapter ? (a67) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (a67) adapter).a.c(false);
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    public void setHoverListener(g67 g67Var) {
        this.F = g67Var;
    }

    @Override // wt3, android.widget.AbsListView
    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
