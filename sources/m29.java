// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class m29 extends pja {
    public final /* synthetic */ en7 i2;
    public final /* synthetic */ gja[] j2;
    public final /* synthetic */ PremiumPreviewFragment k2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m29(PremiumPreviewFragment premiumPreviewFragment, PremiumPreviewFragment premiumPreviewFragment2, Activity activity, Integer num, int i, krd krdVar, int i2, en7 en7Var, gja[] gjaVarArr) {
        super(premiumPreviewFragment2, activity, true, num, i, true, krdVar, i2);
        this.k2 = premiumPreviewFragment;
        this.i2 = en7Var;
        this.j2 = gjaVarArr;
    }

    @Override // pja
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // pja
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.i2.a(l, num);
        gja gjaVar = this.j2[0];
        if (gjaVar != null) {
            this.k2.y0 = null;
            gjaVar.dismiss();
        }
    }
}
