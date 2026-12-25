// default package

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class hf7 extends FrameLayout implements bq2 {
    public final CollapsibleActionView a;

    /* JADX WARN: Multi-variable type inference failed */
    public hf7(View view) {
        super(view.getContext());
        this.a = (CollapsibleActionView) view;
        addView(view);
    }

    @Override // bq2
    public final void onActionViewCollapsed() {
        this.a.onActionViewCollapsed();
    }

    @Override // bq2
    public final void onActionViewExpanded() {
        this.a.onActionViewExpanded();
    }
}
