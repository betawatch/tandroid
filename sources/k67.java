// default package

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class k67 extends FrameLayout implements en2 {
    public final CollapsibleActionView a;

    /* JADX WARN: Multi-variable type inference failed */
    public k67(View view) {
        super(view.getContext());
        this.a = (CollapsibleActionView) view;
        addView(view);
    }

    @Override // en2
    public final void onActionViewCollapsed() {
        this.a.onActionViewCollapsed();
    }

    @Override // en2
    public final void onActionViewExpanded() {
        this.a.onActionViewExpanded();
    }
}
