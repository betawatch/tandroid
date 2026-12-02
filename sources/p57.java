// default package

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class p57 extends FrameLayout implements pm2 {
    public final CollapsibleActionView a;

    /* JADX WARN: Multi-variable type inference failed */
    public p57(View view) {
        super(view.getContext());
        this.a = (CollapsibleActionView) view;
        addView(view);
    }

    @Override // pm2
    public final void onActionViewCollapsed() {
        this.a.onActionViewCollapsed();
    }

    @Override // pm2
    public final void onActionViewExpanded() {
        this.a.onActionViewExpanded();
    }
}
