// default package

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class a77 extends FrameLayout implements hn2 {
    public final CollapsibleActionView a;

    /* JADX WARN: Multi-variable type inference failed */
    public a77(View view) {
        super(view.getContext());
        this.a = (CollapsibleActionView) view;
        addView(view);
    }

    @Override // hn2
    public final void onActionViewCollapsed() {
        this.a.onActionViewCollapsed();
    }

    @Override // hn2
    public final void onActionViewExpanded() {
        this.a.onActionViewExpanded();
    }
}
