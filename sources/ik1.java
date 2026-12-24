// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ik1 extends xja {
    public final /* synthetic */ dk1 i2;
    public final /* synthetic */ oja[] j2;
    public final /* synthetic */ al1 k2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ik1(al1 al1Var, al1 al1Var2, Activity activity, Integer num, int i, h8c h8cVar, int i2, int i3, dk1 dk1Var, oja[] ojaVarArr) {
        super(al1Var2, activity, true, num, i, true, h8cVar, i2, i3);
        this.k2 = al1Var;
        this.i2 = dk1Var;
        this.j2 = ojaVarArr;
    }

    @Override // xja
    public final long getDialogId() {
        return this.k2.a;
    }

    @Override // xja
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // xja
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.i2.a(Long.valueOf(l == null ? 0L : l.longValue()), num, tL_starGiftUnique);
        oja ojaVar = this.j2[0];
        if (ojaVar != null) {
            this.k2.U = null;
            ojaVar.dismiss();
        }
    }
}
