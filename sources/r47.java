// default package

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class r47 extends FrameLayout implements wl2 {
    public final CollapsibleActionView a;

    /* JADX WARN: Multi-variable type inference failed */
    public r47(View view) {
        super(view.getContext());
        this.a = (CollapsibleActionView) view;
        addView(view);
    }

    @Override // wl2
    public final void onActionViewCollapsed() {
        this.a.onActionViewCollapsed();
    }

    @Override // wl2
    public final void onActionViewExpanded() {
        this.a.onActionViewExpanded();
    }
}
