// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class r29 extends oja {
    public final /* synthetic */ PremiumPreviewFragment e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r29(PremiumPreviewFragment premiumPreviewFragment, q29 q29Var) {
        super(q29Var);
        this.e = premiumPreviewFragment;
    }

    @Override // oja, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.y0 = null;
    }
}
