// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class fi1 extends x6a {
    public final /* synthetic */ ai1 f2;
    public final /* synthetic */ n6a[] g2;
    public final /* synthetic */ xi1 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fi1(xi1 xi1Var, xi1 xi1Var2, Activity activity, Integer num, int i, rtb rtbVar, int i2, int i3, ai1 ai1Var, n6a[] n6aVarArr) {
        super(xi1Var2, activity, true, num, i, true, rtbVar, i2, i3);
        this.h2 = xi1Var;
        this.f2 = ai1Var;
        this.g2 = n6aVarArr;
    }

    @Override // x6a
    public final long getDialogId() {
        return this.h2.a;
    }

    @Override // x6a
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // x6a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.f2.a(Long.valueOf(l == null ? 0L : l.longValue()), num, tL_starGiftUnique);
        n6a n6aVar = this.g2[0];
        if (n6aVar != null) {
            this.h2.R = null;
            n6aVar.dismiss();
        }
    }
}
