// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ku8 extends paa {
    public final /* synthetic */ eh7 f2;
    public final /* synthetic */ eaa[] g2;
    public final /* synthetic */ PremiumPreviewFragment h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ku8(PremiumPreviewFragment premiumPreviewFragment, PremiumPreviewFragment premiumPreviewFragment2, Activity activity, Integer num, int i, cyb cybVar, int i2, eh7 eh7Var, eaa[] eaaVarArr) {
        super(premiumPreviewFragment2, activity, true, num, i, true, cybVar, i2);
        this.h2 = premiumPreviewFragment;
        this.f2 = eh7Var;
        this.g2 = eaaVarArr;
    }

    @Override // paa
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // paa
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.f2.a(l, num);
        eaa eaaVar = this.g2[0];
        if (eaaVar != null) {
            this.h2.v0 = null;
            eaaVar.dismiss();
        }
    }
}
