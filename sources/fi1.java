// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class fi1 extends g8a {
    public final /* synthetic */ ai1 f2;
    public final /* synthetic */ w7a[] g2;
    public final /* synthetic */ xi1 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fi1(xi1 xi1Var, xi1 xi1Var2, Activity activity, Integer num, int i, hvb hvbVar, int i2, int i3, ai1 ai1Var, w7a[] w7aVarArr) {
        super(xi1Var2, activity, true, num, i, true, hvbVar, i2, i3);
        this.h2 = xi1Var;
        this.f2 = ai1Var;
        this.g2 = w7aVarArr;
    }

    @Override // g8a
    public final long getDialogId() {
        return this.h2.a;
    }

    @Override // g8a
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // g8a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.f2.a(Long.valueOf(l == null ? 0L : l.longValue()), num, tL_starGiftUnique);
        w7a w7aVar = this.g2[0];
        if (w7aVar != null) {
            this.h2.R = null;
            w7aVar.dismiss();
        }
    }
}
