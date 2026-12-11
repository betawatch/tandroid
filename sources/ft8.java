// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ft8 extends u8a {
    public final /* synthetic */ PremiumPreviewFragment e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ft8(PremiumPreviewFragment premiumPreviewFragment, et8 et8Var) {
        super(et8Var);
        this.e = premiumPreviewFragment;
    }

    @Override // u8a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.v0 = null;
    }
}
