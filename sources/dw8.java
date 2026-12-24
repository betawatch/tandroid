// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class dw8 extends zba {
    public final /* synthetic */ PremiumPreviewFragment e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dw8(PremiumPreviewFragment premiumPreviewFragment, cw8 cw8Var) {
        super(cw8Var);
        this.e = premiumPreviewFragment;
    }

    @Override // zba, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.v0 = null;
    }
}
