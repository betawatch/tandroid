// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class nc8 extends naa {
    public final /* synthetic */ qc8 f2;
    public final /* synthetic */ caa[] g2;
    public final /* synthetic */ rc8 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nc8(rc8 rc8Var, e eVar, Context context, Integer num, int i, ayb aybVar, int i2, int i3, qc8 qc8Var, caa[] caaVarArr) {
        super(eVar, context, true, num, i, true, aybVar, i2, i3);
        this.h2 = rc8Var;
        this.f2 = qc8Var;
        this.g2 = caaVarArr;
    }

    @Override // naa
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // naa
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        rc8 rc8Var = this.h2;
        if (tL_starGiftUnique != null) {
            if (rc8Var.n0) {
                rc8Var.s = null;
                rc8Var.r = mj7.p0(tL_starGiftUnique);
            } else {
                TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                if (!(peerColor instanceof TLRPC.TL_peerColorCollectible)) {
                    return;
                }
                rc8Var.s = (TLRPC.TL_peerColorCollectible) peerColor;
                rc8Var.r = null;
            }
            rc8Var.J = null;
            rc8Var.h = -1;
        } else {
            rc8Var.n = l == null ? 0L : l.longValue();
            rc8Var.r = null;
            rc8Var.s = null;
            rc8Var.J = null;
        }
        this.f2.b(true);
        rc8Var.j(true);
        rc8Var.i();
        rc8Var.f(true);
        caa caaVar = this.g2[0];
        if (caaVar != null) {
            rc8Var.p0 = null;
            caaVar.dismiss();
        }
    }
}
