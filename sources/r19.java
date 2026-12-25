// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class r19 extends oia {
    public final /* synthetic */ PremiumPreviewFragment e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r19(PremiumPreviewFragment premiumPreviewFragment, q19 q19Var) {
        super(q19Var);
        this.e = premiumPreviewFragment;
    }

    @Override // oia, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.y0 = null;
    }
}
