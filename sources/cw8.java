// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class cw8 extends jca {
    public final /* synthetic */ ji7 f2;
    public final /* synthetic */ zba[] g2;
    public final /* synthetic */ PremiumPreviewFragment h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cw8(PremiumPreviewFragment premiumPreviewFragment, PremiumPreviewFragment premiumPreviewFragment2, Activity activity, Integer num, int i, k0c k0cVar, int i2, ji7 ji7Var, zba[] zbaVarArr) {
        super(premiumPreviewFragment2, activity, true, num, i, true, k0cVar, i2);
        this.h2 = premiumPreviewFragment;
        this.f2 = ji7Var;
        this.g2 = zbaVarArr;
    }

    @Override // jca
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // jca
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.f2.a(l, num);
        zba zbaVar = this.g2[0];
        if (zbaVar != null) {
            this.h2.v0 = null;
            zbaVar.dismiss();
        }
    }
}
