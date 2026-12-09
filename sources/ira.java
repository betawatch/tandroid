// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ira extends hra {
    public final /* synthetic */ jra H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ira(jra jraVar, Context context, int i) {
        super(jraVar.e, context, i, false);
        this.H = jraVar;
    }

    @Override // hra, mf9
    public final void f() {
        super.f();
        jra jraVar = this.H;
        kra kraVar = jraVar.e;
        int i = jraVar.a;
        int[] iArr = kra.y2;
        eqa R = kraVar.R(i);
        if (R != null && R.n.getVisibility() == 0) {
            jraVar.d.f();
        }
        if (R != null) {
            apa apaVar = R.w;
            keb kebVar = this.s;
            apaVar.e(kebVar != null && (kebVar.k() || (kraVar.f0() && this.s.g() > 0)), true);
        }
    }
}
