// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ga7 extends lv3 {
    public final byte H;
    public s97 I;
    public t97 J;
    public final byte y;

    public ga7(Context context, boolean z) {
        super(context, z);
        if (1 == fa7.a(context.getResources().getConfiguration())) {
            this.y = (byte) 21;
            this.H = (byte) 22;
        } else {
            this.y = (byte) 22;
            this.H = (byte) 21;
        }
    }

    @Override // lv3, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        m97 m97Var;
        int i;
        int pointToPosition;
        int i2;
        if (this.I != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                i = headerViewListAdapter.getHeadersCount();
                m97Var = (m97) headerViewListAdapter.getWrappedAdapter();
            } else {
                m97Var = (m97) adapter;
                i = 0;
            }
            t97 item = (motionEvent.getAction() == 10 || (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i2 = pointToPosition - i) < 0 || i2 >= m97Var.getCount()) ? null : m97Var.getItem(i2);
            t97 t97Var = this.J;
            if (t97Var != item) {
                p97 p97Var = m97Var.a;
                if (t97Var != null) {
                    this.I.c(p97Var, t97Var);
                }
                this.J = item;
                if (item != null) {
                    this.I.k(p97Var, item);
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
                (adapter instanceof HeaderViewListAdapter ? (m97) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (m97) adapter).a.c(false);
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    public void setHoverListener(s97 s97Var) {
        this.I = s97Var;
    }

    @Override // lv3, android.widget.AbsListView
    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
