// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ot8 extends m9a {
    public final /* synthetic */ lg7 f2;
    public final /* synthetic */ c9a[] g2;
    public final /* synthetic */ PremiumPreviewFragment h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ot8(PremiumPreviewFragment premiumPreviewFragment, PremiumPreviewFragment premiumPreviewFragment2, Activity activity, Integer num, int i, iwb iwbVar, int i2, lg7 lg7Var, c9a[] c9aVarArr) {
        super(premiumPreviewFragment2, activity, true, num, i, true, iwbVar, i2);
        this.h2 = premiumPreviewFragment;
        this.f2 = lg7Var;
        this.g2 = c9aVarArr;
    }

    @Override // m9a
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // m9a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.f2.a(l, num);
        c9a c9aVar = this.g2[0];
        if (c9aVar != null) {
            this.h2.v0 = null;
            c9aVar.dismiss();
        }
    }
}
