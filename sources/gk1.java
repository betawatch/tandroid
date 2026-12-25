// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class gk1 extends xia {
    public final /* synthetic */ bk1 i2;
    public final /* synthetic */ oia[] j2;
    public final /* synthetic */ yk1 k2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gk1(yk1 yk1Var, yk1 yk1Var2, Activity activity, Integer num, int i, z6c z6cVar, int i2, int i3, bk1 bk1Var, oia[] oiaVarArr) {
        super(yk1Var2, activity, true, num, i, true, z6cVar, i2, i3);
        this.k2 = yk1Var;
        this.i2 = bk1Var;
        this.j2 = oiaVarArr;
    }

    @Override // xia
    public final long getDialogId() {
        return this.k2.a;
    }

    @Override // xia
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // xia
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.i2.a(Long.valueOf(l == null ? 0L : l.longValue()), num, tL_starGiftUnique);
        oia oiaVar = this.j2[0];
        if (oiaVar != null) {
            this.k2.U = null;
            oiaVar.dismiss();
        }
    }
}
