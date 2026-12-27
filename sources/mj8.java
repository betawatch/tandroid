// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class mj8 extends pia {
    public final /* synthetic */ pj8 i2;
    public final /* synthetic */ gia[] j2;
    public final /* synthetic */ qj8 k2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mj8(qj8 qj8Var, e eVar, Context context, Integer num, int i, bqd bqdVar, int i2, int i3, pj8 pj8Var, gia[] giaVarArr) {
        super(eVar, context, true, num, i, true, bqdVar, i2, i3);
        this.k2 = qj8Var;
        this.i2 = pj8Var;
        this.j2 = giaVarArr;
    }

    @Override // pia
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // pia
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        qj8 qj8Var = this.k2;
        if (tL_starGiftUnique != null) {
            if (qj8Var.q0) {
                qj8Var.s = null;
                qj8Var.r = wp7.q0(tL_starGiftUnique);
            } else {
                TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                if (!(peerColor instanceof TLRPC.TL_peerColorCollectible)) {
                    return;
                }
                qj8Var.s = (TLRPC.TL_peerColorCollectible) peerColor;
                qj8Var.r = null;
            }
            qj8Var.M = null;
            qj8Var.h = -1;
        } else {
            qj8Var.n = l == null ? 0L : l.longValue();
            qj8Var.r = null;
            qj8Var.s = null;
            qj8Var.M = null;
        }
        this.i2.b(true);
        qj8Var.j(true);
        qj8Var.i();
        qj8Var.f(true);
        gia giaVar = this.j2[0];
        if (giaVar != null) {
            qj8Var.s0 = null;
            giaVar.dismiss();
        }
    }
}
