// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class qi1 extends naa {
    public final /* synthetic */ li1 f2;
    public final /* synthetic */ caa[] g2;
    public final /* synthetic */ ij1 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qi1(ij1 ij1Var, ij1 ij1Var2, Activity activity, Integer num, int i, ayb aybVar, int i2, int i3, li1 li1Var, caa[] caaVarArr) {
        super(ij1Var2, activity, true, num, i, true, aybVar, i2, i3);
        this.h2 = ij1Var;
        this.f2 = li1Var;
        this.g2 = caaVarArr;
    }

    @Override // naa
    public final long getDialogId() {
        return this.h2.a;
    }

    @Override // naa
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // naa
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.f2.a(Long.valueOf(l == null ? 0L : l.longValue()), num, tL_starGiftUnique);
        caa caaVar = this.g2[0];
        if (caaVar != null) {
            this.h2.R = null;
            caaVar.dismiss();
        }
    }
}
