// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class q19 extends xia {
    public final /* synthetic */ ym7 i2;
    public final /* synthetic */ oia[] j2;
    public final /* synthetic */ PremiumPreviewFragment k2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q19(PremiumPreviewFragment premiumPreviewFragment, PremiumPreviewFragment premiumPreviewFragment2, Activity activity, Integer num, int i, z6c z6cVar, int i2, ym7 ym7Var, oia[] oiaVarArr) {
        super(premiumPreviewFragment2, activity, true, num, i, true, z6cVar, i2);
        this.k2 = premiumPreviewFragment;
        this.i2 = ym7Var;
        this.j2 = oiaVarArr;
    }

    @Override // xia
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // xia
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.i2.a(l, num);
        oia oiaVar = this.j2[0];
        if (oiaVar != null) {
            this.k2.y0 = null;
            oiaVar.dismiss();
        }
    }
}
