// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class fj8 extends iia {
    public final /* synthetic */ ij8 i2;
    public final /* synthetic */ zha[] j2;
    public final /* synthetic */ jj8 k2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fj8(jj8 jj8Var, e eVar, Context context, Integer num, int i, f6c f6cVar, int i2, int i3, ij8 ij8Var, zha[] zhaVarArr) {
        super(eVar, context, true, num, i, true, f6cVar, i2, i3);
        this.k2 = jj8Var;
        this.i2 = ij8Var;
        this.j2 = zhaVarArr;
    }

    @Override // iia
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // iia
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        jj8 jj8Var = this.k2;
        if (tL_starGiftUnique != null) {
            if (jj8Var.q0) {
                jj8Var.s = null;
                jj8Var.r = ep7.p0(tL_starGiftUnique);
            } else {
                TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                if (!(peerColor instanceof TLRPC.TL_peerColorCollectible)) {
                    return;
                }
                jj8Var.s = (TLRPC.TL_peerColorCollectible) peerColor;
                jj8Var.r = null;
            }
            jj8Var.M = null;
            jj8Var.h = -1;
        } else {
            jj8Var.n = l == null ? 0L : l.longValue();
            jj8Var.r = null;
            jj8Var.s = null;
            jj8Var.M = null;
        }
        this.i2.b(true);
        jj8Var.j(true);
        jj8Var.i();
        jj8Var.f(true);
        zha zhaVar = this.j2[0];
        if (zhaVar != null) {
            jj8Var.s0 = null;
            zhaVar.dismiss();
        }
    }
}
