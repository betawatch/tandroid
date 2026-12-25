// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class rj8 extends xia {
    public final /* synthetic */ uj8 i2;
    public final /* synthetic */ oia[] j2;
    public final /* synthetic */ vj8 k2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rj8(vj8 vj8Var, e eVar, Context context, Integer num, int i, z6c z6cVar, int i2, int i3, uj8 uj8Var, oia[] oiaVarArr) {
        super(eVar, context, true, num, i, true, z6cVar, i2, i3);
        this.k2 = vj8Var;
        this.i2 = uj8Var;
        this.j2 = oiaVarArr;
    }

    @Override // xia
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // xia
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        vj8 vj8Var = this.k2;
        if (tL_starGiftUnique != null) {
            if (vj8Var.q0) {
                vj8Var.s = null;
                vj8Var.r = cq7.q0(tL_starGiftUnique);
            } else {
                TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                if (!(peerColor instanceof TLRPC.TL_peerColorCollectible)) {
                    return;
                }
                vj8Var.s = (TLRPC.TL_peerColorCollectible) peerColor;
                vj8Var.r = null;
            }
            vj8Var.M = null;
            vj8Var.h = -1;
        } else {
            vj8Var.n = l == null ? 0L : l.longValue();
            vj8Var.r = null;
            vj8Var.s = null;
            vj8Var.M = null;
        }
        this.i2.b(true);
        vj8Var.j(true);
        vj8Var.i();
        vj8Var.f(true);
        oia oiaVar = this.j2[0];
        if (oiaVar != null) {
            vj8Var.s0 = null;
            oiaVar.dismiss();
        }
    }
}
