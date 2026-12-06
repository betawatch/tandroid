// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class js8 extends r8a {
    public final /* synthetic */ ff7 f2;
    public final /* synthetic */ h8a[] g2;
    public final /* synthetic */ PremiumPreviewFragment h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public js8(PremiumPreviewFragment premiumPreviewFragment, PremiumPreviewFragment premiumPreviewFragment2, Activity activity, Integer num, int i, nvb nvbVar, int i2, ff7 ff7Var, h8a[] h8aVarArr) {
        super(premiumPreviewFragment2, activity, true, num, i, true, nvbVar, i2);
        this.h2 = premiumPreviewFragment;
        this.f2 = ff7Var;
        this.g2 = h8aVarArr;
    }

    @Override // r8a
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // r8a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.f2.a(l, num);
        h8a h8aVar = this.g2[0];
        if (h8aVar != null) {
            this.h2.v0 = null;
            h8aVar.dismiss();
        }
    }
}
