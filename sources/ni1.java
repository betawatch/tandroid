// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ni1 extends e9a {
    public final /* synthetic */ ii1 f2;
    public final /* synthetic */ u8a[] g2;
    public final /* synthetic */ fj1 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ni1(fj1 fj1Var, fj1 fj1Var2, Activity activity, Integer num, int i, ewb ewbVar, int i2, int i3, ii1 ii1Var, u8a[] u8aVarArr) {
        super(fj1Var2, activity, true, num, i, true, ewbVar, i2, i3);
        this.h2 = fj1Var;
        this.f2 = ii1Var;
        this.g2 = u8aVarArr;
    }

    @Override // e9a
    public final long getDialogId() {
        return this.h2.a;
    }

    @Override // e9a
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // e9a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.f2.a(Long.valueOf(l == null ? 0L : l.longValue()), num, tL_starGiftUnique);
        u8a u8aVar = this.g2[0];
        if (u8aVar != null) {
            this.h2.R = null;
            u8aVar.dismiss();
        }
    }
}
