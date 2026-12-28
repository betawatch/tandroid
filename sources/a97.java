// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class a97 extends kv3 {
    public final byte H;
    public m87 I;
    public n87 J;
    public final byte y;

    public a97(Context context, boolean z) {
        super(context, z);
        if (1 == z87.a(context.getResources().getConfiguration())) {
            this.y = (byte) 21;
            this.H = (byte) 22;
        } else {
            this.y = (byte) 22;
            this.H = (byte) 21;
        }
    }

    @Override // kv3, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        g87 g87Var;
        int i;
        int pointToPosition;
        int i2;
        if (this.I != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                i = headerViewListAdapter.getHeadersCount();
                g87Var = (g87) headerViewListAdapter.getWrappedAdapter();
            } else {
                g87Var = (g87) adapter;
                i = 0;
            }
            n87 item = (motionEvent.getAction() == 10 || (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i2 = pointToPosition - i) < 0 || i2 >= g87Var.getCount()) ? null : g87Var.getItem(i2);
            n87 n87Var = this.J;
            if (n87Var != item) {
                j87 j87Var = g87Var.a;
                if (n87Var != null) {
                    this.I.c(j87Var, n87Var);
                }
                this.J = item;
                if (item != null) {
                    this.I.k(j87Var, item);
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
            if (i == this.H) {
                setSelection(-1);
                ListAdapter adapter = getAdapter();
                (adapter instanceof HeaderViewListAdapter ? (g87) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (g87) adapter).a.c(false);
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    public void setHoverListener(m87 m87Var) {
        this.I = m87Var;
    }

    @Override // kv3, android.widget.AbsListView
    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
