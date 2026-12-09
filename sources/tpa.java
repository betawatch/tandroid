// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class tpa extends hra {
    public final /* synthetic */ kra H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tpa(kra kraVar, Context context) {
        super(kraVar, context, 0, false);
        this.H = kraVar;
    }

    @Override // hra, mf9
    public final void f() {
        super.f();
        kra kraVar = this.H;
        eqa R = kraVar.R(8);
        if (R != null && R.n.getVisibility() == 0) {
            kraVar.g0.f();
        }
        if (R != null) {
            apa apaVar = R.w;
            keb kebVar = this.s;
            apaVar.e(kebVar != null && (kebVar.k() || (kraVar.f0() && this.s.g() > 0)), true);
        }
    }
}
