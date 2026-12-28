// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class au8 extends v9a {
    public final /* synthetic */ yf7 i2;
    public final /* synthetic */ m9a[] j2;
    public final /* synthetic */ PremiumPreviewFragment k2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public au8(PremiumPreviewFragment premiumPreviewFragment, PremiumPreviewFragment premiumPreviewFragment2, Activity activity, Integer num, int i, wie wieVar, int i2, yf7 yf7Var, m9a[] m9aVarArr) {
        super(premiumPreviewFragment2, activity, true, num, i, true, wieVar, i2);
        this.k2 = premiumPreviewFragment;
        this.i2 = yf7Var;
        this.j2 = m9aVarArr;
    }

    @Override // v9a
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // v9a
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.i2.a(l, num);
        m9a m9aVar = this.j2[0];
        if (m9aVar != null) {
            this.k2.y0 = null;
            m9aVar.dismiss();
        }
    }
}
