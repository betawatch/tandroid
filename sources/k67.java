// default package

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
