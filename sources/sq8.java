// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class sq8 extends x6a {
    public final /* synthetic */ le7 f2;
    public final /* synthetic */ n6a[] g2;
    public final /* synthetic */ PremiumPreviewFragment h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sq8(PremiumPreviewFragment premiumPreviewFragment, PremiumPreviewFragment premiumPreviewFragment2, Activity activity, Integer num, int i, rtb rtbVar, int i2, le7 le7Var, n6a[] n6aVarArr) {
        super(premiumPreviewFragment2, activity, true, num, i, true, rtbVar, i2);
        this.h2 = premiumPreviewFragment;
        this.f2 = le7Var;
        this.g2 = n6aVarArr;
    }

    @Override // x6a
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // x6a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.f2.a(l, num);
        n6a n6aVar = this.g2[0];
        if (n6aVar != null) {
            this.h2.v0 = null;
            n6aVar.dismiss();
        }
    }
}
