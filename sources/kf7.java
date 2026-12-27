// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class kf7 extends ky3 {
    public final byte H;
    public we7 I;
    public xe7 J;
    public final byte y;

    public kf7(Context context, boolean z) {
        super(context, z);
        if (1 == jf7.a(context.getResources().getConfiguration())) {
            this.y = (byte) 21;
            this.H = (byte) 22;
        } else {
            this.y = (byte) 22;
            this.H = (byte) 21;
        }
    }

    @Override // ky3, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        qe7 qe7Var;
        int i;
        int pointToPosition;
        int i2;
        if (this.I != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                i = headerViewListAdapter.getHeadersCount();
                qe7Var = (qe7) headerViewListAdapter.getWrappedAdapter();
            } else {
                qe7Var = (qe7) adapter;
                i = 0;
            }
            xe7 item = (motionEvent.getAction() == 10 || (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i2 = pointToPosition - i) < 0 || i2 >= qe7Var.getCount()) ? null : qe7Var.getItem(i2);
            xe7 xe7Var = this.J;
            if (xe7Var != item) {
                te7 te7Var = qe7Var.a;
                if (xe7Var != null) {
                    this.I.j(te7Var, xe7Var);
                }
                this.J = item;
                if (item != null) {
                    this.I.t(te7Var, item);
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
                (adapter instanceof HeaderViewListAdapter ? (qe7) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (qe7) adapter).a.c(false);
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    public void setHoverListener(we7 we7Var) {
        this.I = we7Var;
    }

    @Override // ky3, android.widget.AbsListView
    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
