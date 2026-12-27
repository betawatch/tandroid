// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class bk1 extends pia {
    public final /* synthetic */ wj1 i2;
    public final /* synthetic */ gia[] j2;
    public final /* synthetic */ tk1 k2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bk1(tk1 tk1Var, tk1 tk1Var2, Activity activity, Integer num, int i, bqd bqdVar, int i2, int i3, wj1 wj1Var, gia[] giaVarArr) {
        super(tk1Var2, activity, true, num, i, true, bqdVar, i2, i3);
        this.k2 = tk1Var;
        this.i2 = wj1Var;
        this.j2 = giaVarArr;
    }

    @Override // pia
    public final long getDialogId() {
        return this.k2.a;
    }

    @Override // pia
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // pia
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.i2.a(Long.valueOf(l == null ? 0L : l.longValue()), num, tL_starGiftUnique);
        gia giaVar = this.j2[0];
        if (giaVar != null) {
            this.k2.U = null;
            giaVar.dismiss();
        }
    }
}
