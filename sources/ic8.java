// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ic8 extends v9a {
    public final /* synthetic */ lc8 i2;
    public final /* synthetic */ m9a[] j2;
    public final /* synthetic */ mc8 k2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ic8(mc8 mc8Var, e eVar, Context context, Integer num, int i, wie wieVar, int i2, int i3, lc8 lc8Var, m9a[] m9aVarArr) {
        super(eVar, context, true, num, i, true, wieVar, i2, i3);
        this.k2 = mc8Var;
        this.i2 = lc8Var;
        this.j2 = m9aVarArr;
    }

    @Override // v9a
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // v9a
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        mc8 mc8Var = this.k2;
        if (tL_starGiftUnique != null) {
            if (mc8Var.q0) {
                mc8Var.s = null;
                mc8Var.r = gj7.q0(tL_starGiftUnique);
            } else {
                TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                if (!(peerColor instanceof TLRPC.TL_peerColorCollectible)) {
                    return;
                }
                mc8Var.s = (TLRPC.TL_peerColorCollectible) peerColor;
                mc8Var.r = null;
            }
            mc8Var.M = null;
            mc8Var.h = -1;
        } else {
            mc8Var.n = l == null ? 0L : l.longValue();
            mc8Var.r = null;
            mc8Var.s = null;
            mc8Var.M = null;
        }
        this.i2.b(true);
        mc8Var.j(true);
        mc8Var.i();
        mc8Var.f(true);
        m9a m9aVar = this.j2[0];
        if (m9aVar != null) {
            mc8Var.s0 = null;
            m9aVar.dismiss();
        }
    }
}
