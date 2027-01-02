// default package

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class l37 extends FrameLayout implements xk2 {
    public final CollapsibleActionView a;

    /* JADX WARN: Multi-variable type inference failed */
    public l37(View view) {
        super(view.getContext());
        this.a = (CollapsibleActionView) view;
        addView(view);
    }

    @Override // xk2
    public final void onActionViewCollapsed() {
        this.a.onActionViewCollapsed();
    }

    @Override // xk2
    public final void onActionViewExpanded() {
        this.a.onActionViewExpanded();
    }
}
