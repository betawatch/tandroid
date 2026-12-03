// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class uq8 extends o6a {
    public final /* synthetic */ PremiumPreviewFragment e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uq8(PremiumPreviewFragment premiumPreviewFragment, tq8 tq8Var) {
        super(tq8Var);
        this.e = premiumPreviewFragment;
    }

    @Override // o6a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.v0 = null;
    }
}
