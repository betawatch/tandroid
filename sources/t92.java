// default package

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class t92 extends m8 {
    public final /* synthetic */ v92 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t92(v92 v92Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = v92Var;
    }

    @Override // m8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        yv1 yv1Var = this.p.K;
        if (yv1Var != null) {
            yv1Var.F6(false, true, 0.0f);
        }
    }
}
