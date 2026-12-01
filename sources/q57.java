// default package

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class q57 extends FrameLayout implements pm2 {
    public final CollapsibleActionView a;

    /* JADX WARN: Multi-variable type inference failed */
    public q57(View view) {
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
