// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class de8 extends jca {
    public final /* synthetic */ ge8 f2;
    public final /* synthetic */ zba[] g2;
    public final /* synthetic */ he8 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public de8(he8 he8Var, e eVar, Context context, Integer num, int i, k0c k0cVar, int i2, int i3, ge8 ge8Var, zba[] zbaVarArr) {
        super(eVar, context, true, num, i, true, k0cVar, i2, i3);
        this.h2 = he8Var;
        this.f2 = ge8Var;
        this.g2 = zbaVarArr;
    }

    @Override // jca
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // jca
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        he8 he8Var = this.h2;
        if (tL_starGiftUnique != null) {
            if (he8Var.n0) {
                he8Var.s = null;
                he8Var.r = pk7.p0(tL_starGiftUnique);
            } else {
                TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                if (!(peerColor instanceof TLRPC.TL_peerColorCollectible)) {
                    return;
                }
                he8Var.s = (TLRPC.TL_peerColorCollectible) peerColor;
                he8Var.r = null;
            }
            he8Var.J = null;
            he8Var.h = -1;
        } else {
            he8Var.n = l == null ? 0L : l.longValue();
            he8Var.r = null;
            he8Var.s = null;
            he8Var.J = null;
        }
        this.f2.b(true);
        he8Var.j(true);
        he8Var.i();
        he8Var.f(true);
        zba zbaVar = this.g2[0];
        if (zbaVar != null) {
            he8Var.p0 = null;
            zbaVar.dismiss();
        }
    }
}
