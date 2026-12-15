// default package

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class t87 extends FrameLayout implements yn2 {
    public final CollapsibleActionView a;

    /* JADX WARN: Multi-variable type inference failed */
    public t87(View view) {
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
