// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class d19 extends iia {
    public final /* synthetic */ tm7 i2;
    public final /* synthetic */ zha[] j2;
    public final /* synthetic */ PremiumPreviewFragment k2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d19(PremiumPreviewFragment premiumPreviewFragment, PremiumPreviewFragment premiumPreviewFragment2, Activity activity, Integer num, int i, f6c f6cVar, int i2, tm7 tm7Var, zha[] zhaVarArr) {
        super(premiumPreviewFragment2, activity, true, num, i, true, f6cVar, i2);
        this.k2 = premiumPreviewFragment;
        this.i2 = tm7Var;
        this.j2 = zhaVarArr;
    }

    @Override // iia
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // iia
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.i2.a(l, num);
        zha zhaVar = this.j2[0];
        if (zhaVar != null) {
            this.k2.y0 = null;
            zhaVar.dismiss();
        }
    }
}
