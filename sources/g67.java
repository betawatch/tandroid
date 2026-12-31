// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class g67 extends vt3 {
    public final byte H;
    public s57 I;
    public t57 J;
    public final byte y;

    public g67(Context context, boolean z) {
        super(context, z);
        if (1 == f67.a(context.getResources().getConfiguration())) {
            this.y = (byte) 21;
            this.H = (byte) 22;
        } else {
            this.y = (byte) 22;
            this.H = (byte) 21;
        }
    }

    @Override // vt3, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        m57 m57Var;
        int i;
        int pointToPosition;
        int i2;
        if (this.I != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                i = headerViewListAdapter.getHeadersCount();
                m57Var = (m57) headerViewListAdapter.getWrappedAdapter();
            } else {
                m57Var = (m57) adapter;
                i = 0;
            }
            t57 item = (motionEvent.getAction() == 10 || (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i2 = pointToPosition - i) < 0 || i2 >= m57Var.getCount()) ? null : m57Var.getItem(i2);
            t57 t57Var = this.J;
            if (t57Var != item) {
                p57 p57Var = m57Var.a;
                if (t57Var != null) {
                    this.I.g(p57Var, t57Var);
                }
                this.J = item;
                if (item != null) {
                    this.I.k(p57Var, item);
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
                (adapter instanceof HeaderViewListAdapter ? (m57) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (m57) adapter).a.c(false);
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    public void setHoverListener(s57 s57Var) {
        this.I = s57Var;
    }

    @Override // vt3, android.widget.AbsListView
    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
