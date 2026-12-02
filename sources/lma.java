// default package

import android.content.Context;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
