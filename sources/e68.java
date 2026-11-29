// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class e68 extends g4a {
    public final /* synthetic */ h68 f2;
    public final /* synthetic */ w3a[] g2;
    public final /* synthetic */ i68 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e68(i68 i68Var, e eVar, Context context, Integer num, int i, wqb wqbVar, int i2, int i3, h68 h68Var, w3a[] w3aVarArr) {
        super(eVar, context, true, num, i, true, wqbVar, i2, i3);
        this.h2 = i68Var;
        this.f2 = h68Var;
        this.g2 = w3aVarArr;
    }

    @Override // g4a
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // g4a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        i68 i68Var = this.h2;
        if (tL_starGiftUnique != null) {
            if (i68Var.n0) {
                i68Var.s = null;
                i68Var.r = ye7.p0(tL_starGiftUnique);
            } else {
                TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                if (!(peerColor instanceof TLRPC.TL_peerColorCollectible)) {
                    return;
                }
                i68Var.s = (TLRPC.TL_peerColorCollectible) peerColor;
                i68Var.r = null;
            }
            i68Var.J = null;
            i68Var.h = -1;
        } else {
            i68Var.n = l == null ? 0L : l.longValue();
            i68Var.r = null;
            i68Var.s = null;
            i68Var.J = null;
        }
        this.f2.b(true);
        i68Var.j(true);
        i68Var.i();
        i68Var.f(true);
        w3a w3aVar = this.g2[0];
        if (w3aVar != null) {
            i68Var.p0 = null;
            w3aVar.dismiss();
        }
    }
}
