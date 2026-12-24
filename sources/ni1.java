// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ni1 extends jca {
    public final /* synthetic */ ii1 f2;
    public final /* synthetic */ zba[] g2;
    public final /* synthetic */ fj1 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ni1(fj1 fj1Var, fj1 fj1Var2, Activity activity, Integer num, int i, k0c k0cVar, int i2, int i3, ii1 ii1Var, zba[] zbaVarArr) {
        super(fj1Var2, activity, true, num, i, true, k0cVar, i2, i3);
        this.h2 = fj1Var;
        this.f2 = ii1Var;
        this.g2 = zbaVarArr;
    }

    @Override // jca
    public final long getDialogId() {
        return this.h2.a;
    }

    @Override // jca
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // jca
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.f2.a(Long.valueOf(l == null ? 0L : l.longValue()), num, tL_starGiftUnique);
        zba zbaVar = this.g2[0];
        if (zbaVar != null) {
            this.h2.R = null;
            zbaVar.dismiss();
        }
    }
}
