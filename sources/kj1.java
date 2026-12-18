// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class kj1 extends iia {
    public final /* synthetic */ fj1 i2;
    public final /* synthetic */ zha[] j2;
    public final /* synthetic */ ck1 k2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kj1(ck1 ck1Var, ck1 ck1Var2, Activity activity, Integer num, int i, f6c f6cVar, int i2, int i3, fj1 fj1Var, zha[] zhaVarArr) {
        super(ck1Var2, activity, true, num, i, true, f6cVar, i2, i3);
        this.k2 = ck1Var;
        this.i2 = fj1Var;
        this.j2 = zhaVarArr;
    }

    @Override // iia
    public final long getDialogId() {
        return this.k2.a;
    }

    @Override // iia
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // iia
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.i2.a(Long.valueOf(l == null ? 0L : l.longValue()), num, tL_starGiftUnique);
        zha zhaVar = this.j2[0];
        if (zhaVar != null) {
            this.k2.U = null;
            zhaVar.dismiss();
        }
    }
}
