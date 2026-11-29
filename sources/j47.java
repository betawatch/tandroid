// default package

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class j47 extends FrameLayout implements tm2 {
    public final CollapsibleActionView a;

    /* JADX WARN: Multi-variable type inference failed */
    public j47(View view) {
        super(view.getContext());
        this.a = (CollapsibleActionView) view;
        addView(view);
    }

    @Override // tm2
    public final void onActionViewCollapsed() {
        this.a.onActionViewCollapsed();
    }

    @Override // tm2
    public final void onActionViewExpanded() {
        this.a.onActionViewExpanded();
    }
}
