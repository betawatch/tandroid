// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class sf7 extends py3 {
    public final byte H;
    public ef7 I;
    public ff7 J;
    public final byte y;

    public sf7(Context context, boolean z) {
        super(context, z);
        if (1 == rf7.a(context.getResources().getConfiguration())) {
            this.y = (byte) 21;
            this.H = (byte) 22;
        } else {
            this.y = (byte) 22;
            this.H = (byte) 21;
        }
    }

    @Override // py3, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        ye7 ye7Var;
        int i;
        int pointToPosition;
        int i2;
        if (this.I != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                i = headerViewListAdapter.getHeadersCount();
                ye7Var = (ye7) headerViewListAdapter.getWrappedAdapter();
            } else {
                ye7Var = (ye7) adapter;
                i = 0;
            }
            ff7 item = (motionEvent.getAction() == 10 || (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i2 = pointToPosition - i) < 0 || i2 >= ye7Var.getCount()) ? null : ye7Var.getItem(i2);
            ff7 ff7Var = this.J;
            if (ff7Var != item) {
                bf7 bf7Var = ye7Var.a;
                if (ff7Var != null) {
                    this.I.i(bf7Var, ff7Var);
                }
                this.J = item;
                if (item != null) {
                    this.I.G(bf7Var, item);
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
                (adapter instanceof HeaderViewListAdapter ? (ye7) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (ye7) adapter).a.c(false);
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    public void setHoverListener(ef7 ef7Var) {
        this.I = ef7Var;
    }

    @Override // py3, android.widget.AbsListView
    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
