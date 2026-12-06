// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class la8 extends r8a {
    public final /* synthetic */ oa8 f2;
    public final /* synthetic */ h8a[] g2;
    public final /* synthetic */ pa8 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public la8(pa8 pa8Var, e eVar, Context context, Integer num, int i, nvb nvbVar, int i2, int i3, oa8 oa8Var, h8a[] h8aVarArr) {
        super(eVar, context, true, num, i, true, nvbVar, i2, i3);
        this.h2 = pa8Var;
        this.f2 = oa8Var;
        this.g2 = h8aVarArr;
    }

    @Override // r8a
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // r8a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        pa8 pa8Var = this.h2;
        if (tL_starGiftUnique != null) {
            if (pa8Var.n0) {
                pa8Var.s = null;
                pa8Var.r = qh7.p0(tL_starGiftUnique);
            } else {
                TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                if (!(peerColor instanceof TLRPC.TL_peerColorCollectible)) {
                    return;
                }
                pa8Var.s = (TLRPC.TL_peerColorCollectible) peerColor;
                pa8Var.r = null;
            }
            pa8Var.J = null;
            pa8Var.h = -1;
        } else {
            pa8Var.n = l == null ? 0L : l.longValue();
            pa8Var.r = null;
            pa8Var.s = null;
            pa8Var.J = null;
        }
        this.f2.b(true);
        pa8Var.j(true);
        pa8Var.i();
        pa8Var.f(true);
        h8a h8aVar = this.g2[0];
        if (h8aVar != null) {
            pa8Var.p0 = null;
            h8aVar.dismiss();
        }
    }
}
