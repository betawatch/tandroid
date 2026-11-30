// default package

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class p37 extends FrameLayout implements vl2 {
    public final CollapsibleActionView a;

    /* JADX WARN: Multi-variable type inference failed */
    public p37(View view) {
        super(view.getContext());
        this.a = (CollapsibleActionView) view;
        addView(view);
    }

    @Override // vl2
    public final void onActionViewCollapsed() {
        this.a.onActionViewCollapsed();
    }

    @Override // vl2
    public final void onActionViewExpanded() {
        this.a.onActionViewExpanded();
    }
}
