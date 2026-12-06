// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class k38 extends ph9 {
    public final /* synthetic */ oib F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k38(oib oibVar, Context context, a48 a48Var, Bitmap bitmap, Bitmap bitmap2, wm0 wm0Var) {
        super(context, a48Var, bitmap, bitmap2, wm0Var);
        this.F = oibVar;
    }

    @Override // ph9
    public final void g(z11 z11Var) {
        int indexOf = z11.a.indexOf(z11Var);
        int i = indexOf + 1;
        if (i <= 1) {
            indexOf = i;
        }
        oib oibVar = this.F;
        oibVar.K0.b(indexOf);
        oibVar.s(z11Var);
    }
}
