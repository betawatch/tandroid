// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class qi1 extends paa {
    public final /* synthetic */ li1 f2;
    public final /* synthetic */ eaa[] g2;
    public final /* synthetic */ ij1 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qi1(ij1 ij1Var, ij1 ij1Var2, Activity activity, Integer num, int i, cyb cybVar, int i2, int i3, li1 li1Var, eaa[] eaaVarArr) {
        super(ij1Var2, activity, true, num, i, true, cybVar, i2, i3);
        this.h2 = ij1Var;
        this.f2 = li1Var;
        this.g2 = eaaVarArr;
    }

    @Override // paa
    public final long getDialogId() {
        return this.h2.a;
    }

    @Override // paa
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // paa
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.f2.a(Long.valueOf(l == null ? 0L : l.longValue()), num, tL_starGiftUnique);
        eaa eaaVar = this.g2[0];
        if (eaaVar != null) {
            this.h2.R = null;
            eaaVar.dismiss();
        }
    }
}
