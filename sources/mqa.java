// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class mqa extends lqa {
    public final /* synthetic */ nqa H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mqa(nqa nqaVar, Context context, int i) {
        super(nqaVar.e, context, i, false);
        this.H = nqaVar;
    }

    @Override // lqa, ie9
    public final void f() {
        super.f();
        nqa nqaVar = this.H;
        oqa oqaVar = nqaVar.e;
        int i = nqaVar.a;
        int[] iArr = oqa.y2;
        jpa R = oqaVar.R(i);
        if (R != null && R.n.getVisibility() == 0) {
            nqaVar.d.f();
        }
        if (R != null) {
            foa foaVar = R.w;
            odb odbVar = this.s;
            foaVar.e(odbVar != null && (odbVar.k() || (oqaVar.f0() && this.s.g() > 0)), true);
        }
    }
}
