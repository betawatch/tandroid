// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ck1 extends pja {
    public final /* synthetic */ xj1 i2;
    public final /* synthetic */ gja[] j2;
    public final /* synthetic */ uk1 k2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ck1(uk1 uk1Var, uk1 uk1Var2, Activity activity, Integer num, int i, krd krdVar, int i2, int i3, xj1 xj1Var, gja[] gjaVarArr) {
        super(uk1Var2, activity, true, num, i, true, krdVar, i2, i3);
        this.k2 = uk1Var;
        this.i2 = xj1Var;
        this.j2 = gjaVarArr;
    }

    @Override // pja
    public final long getDialogId() {
        return this.k2.a;
    }

    @Override // pja
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // pja
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.i2.a(Long.valueOf(l == null ? 0L : l.longValue()), num, tL_starGiftUnique);
        gja gjaVar = this.j2[0];
        if (gjaVar != null) {
            this.k2.U = null;
            gjaVar.dismiss();
        }
    }
}
