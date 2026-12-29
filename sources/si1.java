// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class si1 extends qba {
    public final /* synthetic */ qi1 i2;
    public final /* synthetic */ hba[] j2;
    public final /* synthetic */ kj1 k2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public si1(kj1 kj1Var, kj1 kj1Var2, Activity activity, Integer num, int i, ule uleVar, int i2, int i3, qi1 qi1Var, hba[] hbaVarArr) {
        super(kj1Var2, activity, true, num, i, true, uleVar, i2, i3);
        this.k2 = kj1Var;
        this.i2 = qi1Var;
        this.j2 = hbaVarArr;
    }

    @Override // qba
    public final long getDialogId() {
        return this.k2.a;
    }

    @Override // qba
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // qba
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.i2.a(Long.valueOf(l == null ? 0L : l.longValue()), num, tL_starGiftUnique);
        hba hbaVar = this.j2[0];
        if (hbaVar != null) {
            this.k2.U = null;
            hbaVar.dismiss();
        }
    }
}
