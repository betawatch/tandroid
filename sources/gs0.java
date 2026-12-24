// default package

import android.content.Context;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class gs0 extends ks0 {
    public final /* synthetic */ ls0 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gs0(ls0 ls0Var, Context context) {
        super(ls0Var, context);
        this.s = ls0Var;
    }

    @Override // ks0, gi9
    public final void f() {
        super.f();
        teb tebVar = this.s.s;
        if (tebVar != null) {
            lhb lhbVar = this.e;
            tebVar.e(lhbVar != null && lhbVar.C, true);
        }
    }
}
