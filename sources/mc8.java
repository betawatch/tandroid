// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class mc8 extends maa {
    public final /* synthetic */ pc8 f2;
    public final /* synthetic */ baa[] g2;
    public final /* synthetic */ qc8 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mc8(qc8 qc8Var, e eVar, Context context, Integer num, int i, yxb yxbVar, int i2, int i3, pc8 pc8Var, baa[] baaVarArr) {
        super(eVar, context, true, num, i, true, yxbVar, i2, i3);
        this.h2 = qc8Var;
        this.f2 = pc8Var;
        this.g2 = baaVarArr;
    }

    @Override // maa
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // maa
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        qc8 qc8Var = this.h2;
        if (tL_starGiftUnique != null) {
            if (qc8Var.n0) {
                qc8Var.s = null;
                qc8Var.r = lj7.p0(tL_starGiftUnique);
            } else {
                TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                if (!(peerColor instanceof TLRPC.TL_peerColorCollectible)) {
                    return;
                }
                qc8Var.s = (TLRPC.TL_peerColorCollectible) peerColor;
                qc8Var.r = null;
            }
            qc8Var.J = null;
            qc8Var.h = -1;
        } else {
            qc8Var.n = l == null ? 0L : l.longValue();
            qc8Var.r = null;
            qc8Var.s = null;
            qc8Var.J = null;
        }
        this.f2.b(true);
        qc8Var.j(true);
        qc8Var.i();
        qc8Var.f(true);
        baa baaVar = this.g2[0];
        if (baaVar != null) {
            qc8Var.p0 = null;
            baaVar.dismiss();
        }
    }
}
