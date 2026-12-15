// default package

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class q87 extends FrameLayout implements yn2 {
    public final CollapsibleActionView a;

    /* JADX WARN: Multi-variable type inference failed */
    public q87(View view) {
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
