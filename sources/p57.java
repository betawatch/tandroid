// default package

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class p57 extends FrameLayout implements pm2 {
    public final CollapsibleActionView a;

    /* JADX WARN: Multi-variable type inference failed */
    public p57(View view) {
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
