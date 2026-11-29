// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ei1 extends g4a {
    public final /* synthetic */ zh1 f2;
    public final /* synthetic */ w3a[] g2;
    public final /* synthetic */ wi1 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ei1(wi1 wi1Var, wi1 wi1Var2, Activity activity, Integer num, int i, wqb wqbVar, int i2, int i3, zh1 zh1Var, w3a[] w3aVarArr) {
        super(wi1Var2, activity, true, num, i, true, wqbVar, i2, i3);
        this.h2 = wi1Var;
        this.f2 = zh1Var;
        this.g2 = w3aVarArr;
    }

    @Override // g4a
    public final long getDialogId() {
        return this.h2.a;
    }

    @Override // g4a
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // g4a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.f2.a(Long.valueOf(l == null ? 0L : l.longValue()), num, tL_starGiftUnique);
        w3a w3aVar = this.g2[0];
        if (w3aVar != null) {
            this.h2.R = null;
            w3aVar.dismiss();
        }
    }
}
