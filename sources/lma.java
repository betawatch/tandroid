// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class lma extends yna {
    public final /* synthetic */ eoa h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lma(eoa eoaVar, Context context) {
        super(eoaVar, context);
        this.h = eoaVar;
    }

    @Override // bc9
    public final void f() {
        super.f();
        eoa eoaVar = this.h;
        zma P = eoaVar.P(0);
        if (P == null || P.n.getVisibility() != 0) {
            return;
        }
        eoaVar.L.f();
    }
}
