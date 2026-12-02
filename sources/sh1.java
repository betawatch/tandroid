// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class sh1 extends i6a {
    public final /* synthetic */ nh1 f2;
    public final /* synthetic */ y5a[] g2;
    public final /* synthetic */ ki1 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sh1(ki1 ki1Var, ki1 ki1Var2, Activity activity, Integer num, int i, atb atbVar, int i2, int i3, nh1 nh1Var, y5a[] y5aVarArr) {
        super(ki1Var2, activity, true, num, i, true, atbVar, i2, i3);
        this.h2 = ki1Var;
        this.f2 = nh1Var;
        this.g2 = y5aVarArr;
    }

    @Override // i6a
    public final long getDialogId() {
        return this.h2.a;
    }

    @Override // i6a
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // i6a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.f2.a(Long.valueOf(l == null ? 0L : l.longValue()), num, tL_starGiftUnique);
        y5a y5aVar = this.g2[0];
        if (y5aVar != null) {
            this.h2.R = null;
            y5aVar.dismiss();
        }
    }
}
