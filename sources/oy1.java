// default package

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class oy1 extends o8 {
    public final /* synthetic */ ChatActivityEnterView p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oy1(ChatActivityEnterView chatActivityEnterView, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = chatActivityEnterView;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        this.p.K0.invalidate();
    }
}
