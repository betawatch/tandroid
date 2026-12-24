// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class sk8 extends xja {
    public final /* synthetic */ vk8 i2;
    public final /* synthetic */ oja[] j2;
    public final /* synthetic */ wk8 k2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sk8(wk8 wk8Var, e eVar, Context context, Integer num, int i, h8c h8cVar, int i2, int i3, vk8 vk8Var, oja[] ojaVarArr) {
        super(eVar, context, true, num, i, true, h8cVar, i2, i3);
        this.k2 = wk8Var;
        this.i2 = vk8Var;
        this.j2 = ojaVarArr;
    }

    @Override // xja
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // xja
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        wk8 wk8Var = this.k2;
        if (tL_starGiftUnique != null) {
            if (wk8Var.q0) {
                wk8Var.s = null;
                wk8Var.r = pq7.p0(tL_starGiftUnique);
            } else {
                TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                if (!(peerColor instanceof TLRPC.TL_peerColorCollectible)) {
                    return;
                }
                wk8Var.s = (TLRPC.TL_peerColorCollectible) peerColor;
                wk8Var.r = null;
            }
            wk8Var.M = null;
            wk8Var.h = -1;
        } else {
            wk8Var.n = l == null ? 0L : l.longValue();
            wk8Var.r = null;
            wk8Var.s = null;
            wk8Var.M = null;
        }
        this.i2.b(true);
        wk8Var.j(true);
        wk8Var.i();
        wk8Var.f(true);
        oja ojaVar = this.j2[0];
        if (ojaVar != null) {
            wk8Var.s0 = null;
            ojaVar.dismiss();
        }
    }
}
