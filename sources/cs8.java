// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class cs8 extends g8a {
    public final /* synthetic */ xe7 f2;
    public final /* synthetic */ w7a[] g2;
    public final /* synthetic */ PremiumPreviewFragment h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cs8(PremiumPreviewFragment premiumPreviewFragment, PremiumPreviewFragment premiumPreviewFragment2, Activity activity, Integer num, int i, hvb hvbVar, int i2, xe7 xe7Var, w7a[] w7aVarArr) {
        super(premiumPreviewFragment2, activity, true, num, i, true, hvbVar, i2);
        this.h2 = premiumPreviewFragment;
        this.f2 = xe7Var;
        this.g2 = w7aVarArr;
    }

    @Override // g8a
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // g8a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.f2.a(l, num);
        w7a w7aVar = this.g2[0];
        if (w7aVar != null) {
            this.h2.v0 = null;
            w7aVar.dismiss();
        }
    }
}
