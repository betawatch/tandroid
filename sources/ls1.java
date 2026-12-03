// default package

import android.content.Context;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ls1 extends kf2 {
    public final /* synthetic */ cw1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ls1(cw1 cw1Var, Context context) {
        super(context);
        this.f = cw1Var;
    }

    @Override // kf2
    public final void a(boolean z) {
        cw1 cw1Var = this.f;
        cw1Var.F5();
        cw1Var.D5();
        cw1Var.G5();
        cw1Var.H5();
        it1 it1Var = cw1Var.Qb;
        if (it1Var != null) {
            it1Var.setTranslationY(cw1Var.V9 + getCurrentHeight());
        }
        if (!z) {
            cw1Var.N7();
        } else {
            cw1Var.ca = true;
            cw1Var.Qc();
        }
    }
}
