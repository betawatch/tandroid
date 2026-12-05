// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ea8 extends g8a {
    public final /* synthetic */ ha8 f2;
    public final /* synthetic */ w7a[] g2;
    public final /* synthetic */ ia8 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ea8(ia8 ia8Var, e eVar, Context context, Integer num, int i, hvb hvbVar, int i2, int i3, ha8 ha8Var, w7a[] w7aVarArr) {
        super(eVar, context, true, num, i, true, hvbVar, i2, i3);
        this.h2 = ia8Var;
        this.f2 = ha8Var;
        this.g2 = w7aVarArr;
    }

    @Override // g8a
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // g8a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        ia8 ia8Var = this.h2;
        if (tL_starGiftUnique != null) {
            if (ia8Var.n0) {
                ia8Var.s = null;
                ia8Var.r = kh7.p0(tL_starGiftUnique);
            } else {
                TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                if (!(peerColor instanceof TLRPC.TL_peerColorCollectible)) {
                    return;
                }
                ia8Var.s = (TLRPC.TL_peerColorCollectible) peerColor;
                ia8Var.r = null;
            }
            ia8Var.J = null;
            ia8Var.h = -1;
        } else {
            ia8Var.n = l == null ? 0L : l.longValue();
            ia8Var.r = null;
            ia8Var.s = null;
            ia8Var.J = null;
        }
        this.f2.b(true);
        ia8Var.j(true);
        ia8Var.i();
        ia8Var.f(true);
        w7a w7aVar = this.g2[0];
        if (w7aVar != null) {
            ia8Var.p0 = null;
            w7aVar.dismiss();
        }
    }
}
