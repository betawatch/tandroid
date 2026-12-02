// default package

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
