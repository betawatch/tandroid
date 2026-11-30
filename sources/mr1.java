// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class mr1 extends ce2 {
    public final /* synthetic */ cv1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mr1(cv1 cv1Var, Context context) {
        super(context);
        this.f = cv1Var;
    }

    @Override // ce2
    public final void a(boolean z) {
        cv1 cv1Var = this.f;
        cv1Var.E5();
        cv1Var.C5();
        cv1Var.F5();
        cv1Var.G5();
        is1 is1Var = cv1Var.Qb;
        if (is1Var != null) {
            is1Var.setTranslationY(cv1Var.V9 + getCurrentHeight());
        }
        if (!z) {
            cv1Var.M7();
        } else {
            cv1Var.ca = true;
            cv1Var.Qc();
        }
    }
}
