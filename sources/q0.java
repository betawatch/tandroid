// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class q0 extends jca {
    public final /* synthetic */ zba[] f2;
    public final /* synthetic */ s0 g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(s0 s0Var, Context context, Integer num, k0c k0cVar, zba[] zbaVarArr) {
        super(null, context, true, num, 15, k0cVar);
        this.g2 = s0Var;
        this.f2 = zbaVarArr;
    }

    @Override // jca
    public final boolean E(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        return tL_starGiftUnique == null || a9b.v(this.g2.a, false).k(tL_starGiftUnique.id) == null || pk7.e1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // jca
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        s0 s0Var = this.g2;
        s0Var.Y1 = l;
        s0Var.W0();
        s0Var.V0();
        zba zbaVar = this.f2[0];
        if (zbaVar != null) {
            s0Var.Z1 = null;
            zbaVar.dismiss();
        }
    }
}
