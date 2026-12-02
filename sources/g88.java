// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class g88 extends i6a {
    public final /* synthetic */ j88 f2;
    public final /* synthetic */ y5a[] g2;
    public final /* synthetic */ k88 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g88(k88 k88Var, e eVar, Context context, Integer num, int i, atb atbVar, int i2, int i3, j88 j88Var, y5a[] y5aVarArr) {
        super(eVar, context, true, num, i, true, atbVar, i2, i3);
        this.h2 = k88Var;
        this.f2 = j88Var;
        this.g2 = y5aVarArr;
    }

    @Override // i6a
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // i6a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        k88 k88Var = this.h2;
        if (tL_starGiftUnique != null) {
            if (k88Var.n0) {
                k88Var.s = null;
                k88Var.r = fg7.p0(tL_starGiftUnique);
            } else {
                TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                if (!(peerColor instanceof TLRPC.TL_peerColorCollectible)) {
                    return;
                }
                k88Var.s = (TLRPC.TL_peerColorCollectible) peerColor;
                k88Var.r = null;
            }
            k88Var.J = null;
            k88Var.h = -1;
        } else {
            k88Var.n = l == null ? 0L : l.longValue();
            k88Var.r = null;
            k88Var.s = null;
            k88Var.J = null;
        }
        this.f2.b(true);
        k88Var.j(true);
        k88Var.i();
        k88Var.f(true);
        y5a y5aVar = this.g2[0];
        if (y5aVar != null) {
            k88Var.p0 = null;
            y5aVar.dismiss();
        }
    }
}
