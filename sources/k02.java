// default package

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class k02 extends o8 {
    public final /* synthetic */ ChatActivityEnterView p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k02(ChatActivityEnterView chatActivityEnterView, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = chatActivityEnterView;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        this.p.N0.invalidate();
    }
}
