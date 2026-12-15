// default package

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class n87 extends FrameLayout implements yn2 {
    public final CollapsibleActionView a;

    /* JADX WARN: Multi-variable type inference failed */
    public n87(View view) {
        super(view.getContext());
        this.a = (CollapsibleActionView) view;
        addView(view);
    }

    @Override // yn2
    public final void onActionViewCollapsed() {
        this.a.onActionViewCollapsed();
    }

    @Override // yn2
    public final void onActionViewExpanded() {
        this.a.onActionViewExpanded();
    }
}
