// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class m19 extends pia {
    public final /* synthetic */ pm7 i2;
    public final /* synthetic */ gia[] j2;
    public final /* synthetic */ PremiumPreviewFragment k2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m19(PremiumPreviewFragment premiumPreviewFragment, PremiumPreviewFragment premiumPreviewFragment2, Activity activity, Integer num, int i, bqd bqdVar, int i2, pm7 pm7Var, gia[] giaVarArr) {
        super(premiumPreviewFragment2, activity, true, num, i, true, bqdVar, i2);
        this.k2 = premiumPreviewFragment;
        this.i2 = pm7Var;
        this.j2 = giaVarArr;
    }

    @Override // pia
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // pia
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.i2.a(l, num);
        gia giaVar = this.j2[0];
        if (giaVar != null) {
            this.k2.y0 = null;
            giaVar.dismiss();
        }
    }
}
