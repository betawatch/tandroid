// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class iu8 extends naa {
    public final /* synthetic */ ch7 f2;
    public final /* synthetic */ caa[] g2;
    public final /* synthetic */ PremiumPreviewFragment h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iu8(PremiumPreviewFragment premiumPreviewFragment, PremiumPreviewFragment premiumPreviewFragment2, Activity activity, Integer num, int i, ayb aybVar, int i2, ch7 ch7Var, caa[] caaVarArr) {
        super(premiumPreviewFragment2, activity, true, num, i, true, aybVar, i2);
        this.h2 = premiumPreviewFragment;
        this.f2 = ch7Var;
        this.g2 = caaVarArr;
    }

    @Override // naa
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // naa
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.f2.a(l, num);
        caa caaVar = this.g2[0];
        if (caaVar != null) {
            this.h2.v0 = null;
            caaVar.dismiss();
        }
    }
}
