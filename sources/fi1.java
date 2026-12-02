// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class fi1 extends y6a {
    public final /* synthetic */ ai1 f2;
    public final /* synthetic */ o6a[] g2;
    public final /* synthetic */ xi1 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fi1(xi1 xi1Var, xi1 xi1Var2, Activity activity, Integer num, int i, stb stbVar, int i2, int i3, ai1 ai1Var, o6a[] o6aVarArr) {
        super(xi1Var2, activity, true, num, i, true, stbVar, i2, i3);
        this.h2 = xi1Var;
        this.f2 = ai1Var;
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
