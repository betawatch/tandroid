// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class eu8 extends jaa {
    public final /* synthetic */ yg7 f2;
    public final /* synthetic */ y9a[] g2;
    public final /* synthetic */ PremiumPreviewFragment h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eu8(PremiumPreviewFragment premiumPreviewFragment, PremiumPreviewFragment premiumPreviewFragment2, Activity activity, Integer num, int i, rxb rxbVar, int i2, yg7 yg7Var, y9a[] y9aVarArr) {
        super(premiumPreviewFragment2, activity, true, num, i, true, rxbVar, i2);
        this.h2 = premiumPreviewFragment;
        this.f2 = yg7Var;
        this.g2 = y9aVarArr;
    }

    @Override // jaa
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // jaa
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.f2.a(l, num);
        y9a y9aVar = this.g2[0];
        if (y9aVar != null) {
            this.h2.v0 = null;
            y9aVar.dismiss();
        }
    }
}
