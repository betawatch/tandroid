// default package

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class nf7 extends FrameLayout implements vp2 {
    public final CollapsibleActionView a;

    /* JADX WARN: Multi-variable type inference failed */
    public nf7(View view) {
        super(view.getContext());
        this.a = (CollapsibleActionView) view;
        addView(view);
    }

    @Override // vp2
    public final void onActionViewCollapsed() {
        this.a.onActionViewCollapsed();
    }

    @Override // vp2
    public final void onActionViewExpanded() {
        this.a.onActionViewExpanded();
    }
}
