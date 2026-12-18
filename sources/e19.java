// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class e19 extends zha {
    public final /* synthetic */ PremiumPreviewFragment e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e19(PremiumPreviewFragment premiumPreviewFragment, d19 d19Var) {
        super(d19Var);
        this.e = premiumPreviewFragment;
    }

    @Override // zha, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.y0 = null;
    }
}
