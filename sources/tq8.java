// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class tq8 extends y6a {
    public final /* synthetic */ me7 f2;
    public final /* synthetic */ o6a[] g2;
    public final /* synthetic */ PremiumPreviewFragment h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tq8(PremiumPreviewFragment premiumPreviewFragment, PremiumPreviewFragment premiumPreviewFragment2, Activity activity, Integer num, int i, stb stbVar, int i2, me7 me7Var, o6a[] o6aVarArr) {
        super(premiumPreviewFragment2, activity, true, num, i, true, stbVar, i2);
        this.h2 = premiumPreviewFragment;
        this.f2 = me7Var;
        this.g2 = o6aVarArr;
    }

    @Override // y6a
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // y6a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.f2.a(l, num);
        o6a o6aVar = this.g2[0];
        if (o6aVar != null) {
            this.h2.v0 = null;
            o6aVar.dismiss();
        }
    }
}
