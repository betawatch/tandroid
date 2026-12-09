// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class pi1 extends m9a {
    public final /* synthetic */ ki1 f2;
    public final /* synthetic */ c9a[] g2;
    public final /* synthetic */ hj1 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pi1(hj1 hj1Var, hj1 hj1Var2, Activity activity, Integer num, int i, iwb iwbVar, int i2, int i3, ki1 ki1Var, c9a[] c9aVarArr) {
        super(hj1Var2, activity, true, num, i, true, iwbVar, i2, i3);
        this.h2 = hj1Var;
        this.f2 = ki1Var;
        this.g2 = c9aVarArr;
    }

    @Override // m9a
    public final long getDialogId() {
        return this.h2.a;
    }

    @Override // m9a
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // m9a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.f2.a(Long.valueOf(l == null ? 0L : l.longValue()), num, tL_starGiftUnique);
        c9a c9aVar = this.g2[0];
        if (c9aVar != null) {
            this.h2.R = null;
            c9aVar.dismiss();
        }
    }
}
