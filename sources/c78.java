// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class c78 extends f5a {
    public final /* synthetic */ f78 f2;
    public final /* synthetic */ v4a[] g2;
    public final /* synthetic */ g78 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c78(g78 g78Var, e eVar, Context context, Integer num, int i, trb trbVar, int i2, int i3, f78 f78Var, v4a[] v4aVarArr) {
        super(eVar, context, true, num, i, true, trbVar, i2, i3);
        this.h2 = g78Var;
        this.f2 = f78Var;
        this.g2 = v4aVarArr;
    }

    @Override // f5a
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // f5a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        g78 g78Var = this.h2;
        if (tL_starGiftUnique != null) {
            if (g78Var.n0) {
                g78Var.s = null;
                g78Var.r = ef7.p0(tL_starGiftUnique);
            } else {
                TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                if (!(peerColor instanceof TLRPC.TL_peerColorCollectible)) {
                    return;
                }
                g78Var.s = (TLRPC.TL_peerColorCollectible) peerColor;
                g78Var.r = null;
            }
            g78Var.J = null;
            g78Var.h = -1;
        } else {
            g78Var.n = l == null ? 0L : l.longValue();
            g78Var.r = null;
            g78Var.s = null;
            g78Var.J = null;
        }
        this.f2.b(true);
        g78Var.j(true);
        g78Var.i();
        g78Var.f(true);
        v4a v4aVar = this.g2[0];
        if (v4aVar != null) {
            g78Var.p0 = null;
            v4aVar.dismiss();
        }
    }
}
