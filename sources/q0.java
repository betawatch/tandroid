// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class q0 extends y6a {
    public final /* synthetic */ o6a[] f2;
    public final /* synthetic */ s0 g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(s0 s0Var, Context context, Integer num, stb stbVar, o6a[] o6aVarArr) {
        super(null, context, true, num, 15, stbVar);
        this.g2 = s0Var;
        this.f2 = o6aVarArr;
    }

    @Override // y6a
    public final boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        return tL_starGiftUnique == null || c3b.v(this.g2.a, false).k(tL_starGiftUnique.id) == null || zg7.e1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // y6a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        s0 s0Var = this.g2;
        s0Var.Y1 = l;
        s0Var.V0();
        s0Var.U0();
        o6a o6aVar = this.f2[0];
        if (o6aVar != null) {
            s0Var.Z1 = null;
            o6aVar.dismiss();
        }
    }
}
