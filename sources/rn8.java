// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class rn8 extends y3a {
    public final /* synthetic */ qb7 f2;
    public final /* synthetic */ o3a[] g2;
    public final /* synthetic */ PremiumPreviewFragment h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rn8(PremiumPreviewFragment premiumPreviewFragment, PremiumPreviewFragment premiumPreviewFragment2, Activity activity, Integer num, int i, kqb kqbVar, int i2, qb7 qb7Var, o3a[] o3aVarArr) {
        super(premiumPreviewFragment2, activity, true, num, i, true, kqbVar, i2);
        this.h2 = premiumPreviewFragment;
        this.f2 = qb7Var;
        this.g2 = o3aVarArr;
    }

    @Override // y3a
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // y3a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.f2.a(l, num);
        o3a o3aVar = this.g2[0];
        if (o3aVar != null) {
            this.h2.v0 = null;
            o3aVar.dismiss();
        }
    }
}
