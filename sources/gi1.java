// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class gi1 extends y6a {
    public final /* synthetic */ bi1 f2;
    public final /* synthetic */ o6a[] g2;
    public final /* synthetic */ yi1 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gi1(yi1 yi1Var, yi1 yi1Var2, Activity activity, Integer num, int i, stb stbVar, int i2, int i3, bi1 bi1Var, o6a[] o6aVarArr) {
        super(yi1Var2, activity, true, num, i, true, stbVar, i2, i3);
        this.h2 = yi1Var;
        this.f2 = bi1Var;
        this.g2 = o6aVarArr;
    }

    @Override // y6a
    public final long getDialogId() {
        return this.h2.a;
    }

    @Override // y6a
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // y6a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.f2.a(Long.valueOf(l == null ? 0L : l.longValue()), num, tL_starGiftUnique);
        o6a o6aVar = this.g2[0];
        if (o6aVar != null) {
            this.h2.R = null;
            o6aVar.dismiss();
        }
    }
}
