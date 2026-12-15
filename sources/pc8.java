// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class pc8 extends paa {
    public final /* synthetic */ sc8 f2;
    public final /* synthetic */ eaa[] g2;
    public final /* synthetic */ tc8 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pc8(tc8 tc8Var, e eVar, Context context, Integer num, int i, cyb cybVar, int i2, int i3, sc8 sc8Var, eaa[] eaaVarArr) {
        super(eVar, context, true, num, i, true, cybVar, i2, i3);
        this.h2 = tc8Var;
        this.f2 = sc8Var;
        this.g2 = eaaVarArr;
    }

    @Override // paa
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // paa
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        tc8 tc8Var = this.h2;
        if (tL_starGiftUnique != null) {
            if (tc8Var.n0) {
                tc8Var.s = null;
                tc8Var.r = oj7.p0(tL_starGiftUnique);
            } else {
                TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                if (!(peerColor instanceof TLRPC.TL_peerColorCollectible)) {
                    return;
                }
                tc8Var.s = (TLRPC.TL_peerColorCollectible) peerColor;
                tc8Var.r = null;
            }
            tc8Var.J = null;
            tc8Var.h = -1;
        } else {
            tc8Var.n = l == null ? 0L : l.longValue();
            tc8Var.r = null;
            tc8Var.s = null;
            tc8Var.J = null;
        }
        this.f2.b(true);
        tc8Var.j(true);
        tc8Var.i();
        tc8Var.f(true);
        eaa eaaVar = this.g2[0];
        if (eaaVar != null) {
            tc8Var.p0 = null;
            eaaVar.dismiss();
        }
    }
}
