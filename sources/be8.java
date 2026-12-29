// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class be8 extends qba {
    public final /* synthetic */ ee8 i2;
    public final /* synthetic */ hba[] j2;
    public final /* synthetic */ fe8 k2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public be8(fe8 fe8Var, e eVar, Context context, Integer num, int i, ule uleVar, int i2, int i3, ee8 ee8Var, hba[] hbaVarArr) {
        super(eVar, context, true, num, i, true, uleVar, i2, i3);
        this.k2 = fe8Var;
        this.i2 = ee8Var;
        this.j2 = hbaVarArr;
    }

    @Override // qba
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // qba
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        fe8 fe8Var = this.k2;
        if (tL_starGiftUnique != null) {
            if (fe8Var.q0) {
                fe8Var.s = null;
                fe8Var.r = mk7.q0(tL_starGiftUnique);
            } else {
                TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                if (!(peerColor instanceof TLRPC.TL_peerColorCollectible)) {
                    return;
                }
                fe8Var.s = (TLRPC.TL_peerColorCollectible) peerColor;
                fe8Var.r = null;
            }
            fe8Var.M = null;
            fe8Var.h = -1;
        } else {
            fe8Var.n = l == null ? 0L : l.longValue();
            fe8Var.r = null;
            fe8Var.s = null;
            fe8Var.M = null;
        }
        this.i2.b(true);
        fe8Var.j(true);
        fe8Var.i();
        fe8Var.f(true);
        hba hbaVar = this.j2[0];
        if (hbaVar != null) {
            fe8Var.s0 = null;
            hbaVar.dismiss();
        }
    }
}
