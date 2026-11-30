// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class gh1 extends f5a {
    public final /* synthetic */ bh1 f2;
    public final /* synthetic */ v4a[] g2;
    public final /* synthetic */ yh1 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gh1(yh1 yh1Var, yh1 yh1Var2, Activity activity, Integer num, int i, trb trbVar, int i2, int i3, bh1 bh1Var, v4a[] v4aVarArr) {
        super(yh1Var2, activity, true, num, i, true, trbVar, i2, i3);
        this.h2 = yh1Var;
        this.f2 = bh1Var;
        this.g2 = v4aVarArr;
    }

    @Override // f5a
    public final long getDialogId() {
        return this.h2.a;
    }

    @Override // f5a
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // f5a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.f2.a(Long.valueOf(l == null ? 0L : l.longValue()), num, tL_starGiftUnique);
        v4a v4aVar = this.g2[0];
        if (v4aVar != null) {
            this.h2.R = null;
            v4aVar.dismiss();
        }
    }
}
