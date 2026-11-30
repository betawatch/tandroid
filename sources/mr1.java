// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class mr1 extends be2 {
    public final /* synthetic */ cv1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mr1(cv1 cv1Var, Context context) {
        super(context);
        this.f = cv1Var;
    }

    @Override // be2
    public final void a(boolean z) {
        cv1 cv1Var = this.f;
        cv1Var.E5();
        cv1Var.C5();
        cv1Var.F5();
        cv1Var.G5();
        is1 is1Var = cv1Var.Nb;
        if (is1Var != null) {
            is1Var.setTranslationY(cv1Var.U9 + getCurrentHeight());
        }
        if (!z) {
            cv1Var.N7();
        } else {
            cv1Var.ba = true;
            cv1Var.Qc();
        }
    }
}
