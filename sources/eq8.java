// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class eq8 extends i6a {
    public final /* synthetic */ td7 f2;
    public final /* synthetic */ y5a[] g2;
    public final /* synthetic */ PremiumPreviewFragment h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eq8(PremiumPreviewFragment premiumPreviewFragment, PremiumPreviewFragment premiumPreviewFragment2, Activity activity, Integer num, int i, atb atbVar, int i2, td7 td7Var, y5a[] y5aVarArr) {
        super(premiumPreviewFragment2, activity, true, num, i, true, atbVar, i2);
        this.h2 = premiumPreviewFragment;
        this.f2 = td7Var;
        this.g2 = y5aVarArr;
    }

    @Override // i6a
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // i6a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.f2.a(l, num);
        y5a y5aVar = this.g2[0];
        if (y5aVar != null) {
            this.h2.v0 = null;
            y5aVar.dismiss();
        }
    }
}
