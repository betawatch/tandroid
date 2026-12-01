// default package

import android.content.Context;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
