// default package

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class je7 extends FrameLayout implements bp2 {
    public final CollapsibleActionView a;

    /* JADX WARN: Multi-variable type inference failed */
    public je7(View view) {
        super(view.getContext());
        this.a = (CollapsibleActionView) view;
        addView(view);
    }

    @Override // bp2
    public final void onActionViewCollapsed() {
        this.a.onActionViewCollapsed();
    }

    @Override // bp2
    public final void onActionViewExpanded() {
        this.a.onActionViewExpanded();
    }
}
