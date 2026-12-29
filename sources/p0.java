// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class p0 extends qba {
    public final /* synthetic */ hba[] i2;
    public final /* synthetic */ r0 j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(r0 r0Var, Context context, Integer num, ule uleVar, hba[] hbaVarArr) {
        super(null, context, true, num, 15, uleVar);
        this.j2 = r0Var;
        this.i2 = hbaVarArr;
    }

    @Override // qba
    public final boolean E(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        return tL_starGiftUnique == null || h7b.v(this.j2.a, false).k(tL_starGiftUnique.id) == null || mk7.g1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // qba
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        r0 r0Var = this.j2;
        r0Var.b2 = l;
        r0Var.W0();
        r0Var.V0();
        hba hbaVar = this.i2[0];
        if (hbaVar != null) {
            r0Var.c2 = null;
            hbaVar.dismiss();
        }
    }
}
