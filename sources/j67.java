// default package

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class j67 extends FrameLayout implements dn2 {
    public final CollapsibleActionView a;

    /* JADX WARN: Multi-variable type inference failed */
    public j67(View view) {
        super(view.getContext());
        this.a = (CollapsibleActionView) view;
        addView(view);
    }

    @Override // dn2
    public final void onActionViewCollapsed() {
        this.a.onActionViewCollapsed();
    }

    @Override // dn2
    public final void onActionViewExpanded() {
        this.a.onActionViewExpanded();
    }
}
