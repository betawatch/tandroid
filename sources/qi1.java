// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class qi1 extends maa {
    public final /* synthetic */ li1 f2;
    public final /* synthetic */ baa[] g2;
    public final /* synthetic */ ij1 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qi1(ij1 ij1Var, ij1 ij1Var2, Activity activity, Integer num, int i, yxb yxbVar, int i2, int i3, li1 li1Var, baa[] baaVarArr) {
        super(ij1Var2, activity, true, num, i, true, yxbVar, i2, i3);
        this.h2 = ij1Var;
        this.f2 = li1Var;
        this.g2 = baaVarArr;
    }

    @Override // maa
    public final long getDialogId() {
        return this.h2.a;
    }

    @Override // maa
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // maa
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.f2.a(Long.valueOf(l == null ? 0L : l.longValue()), num, tL_starGiftUnique);
        baa baaVar = this.g2[0];
        if (baaVar != null) {
            this.h2.R = null;
            baaVar.dismiss();
        }
    }
}
