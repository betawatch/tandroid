// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class gh1 extends y3a {
    public final /* synthetic */ bh1 f2;
    public final /* synthetic */ o3a[] g2;
    public final /* synthetic */ yh1 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gh1(yh1 yh1Var, yh1 yh1Var2, Activity activity, Integer num, int i, kqb kqbVar, int i2, int i3, bh1 bh1Var, o3a[] o3aVarArr) {
        super(yh1Var2, activity, true, num, i, true, kqbVar, i2, i3);
        this.h2 = yh1Var;
        this.f2 = bh1Var;
        this.g2 = o3aVarArr;
    }

    @Override // y3a
    public final long getDialogId() {
        return this.h2.a;
    }

    @Override // y3a
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // y3a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.f2.a(Long.valueOf(l == null ? 0L : l.longValue()), num, tL_starGiftUnique);
        o3a o3aVar = this.g2[0];
        if (o3aVar != null) {
            this.h2.R = null;
            o3aVar.dismiss();
        }
    }
}
