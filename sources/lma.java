// default package

import android.content.Context;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class lma extends zna {
    public final /* synthetic */ foa h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lma(foa foaVar, Context context) {
        super(foaVar, context);
        this.h = foaVar;
    }

    @Override // cc9
    public final void f() {
        super.f();
        foa foaVar = this.h;
        zma P = foaVar.P(0);
        if (P == null || P.n.getVisibility() != 0) {
            return;
        }
        foaVar.L.f();
    }
}
