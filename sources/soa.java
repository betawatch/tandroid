// default package

import android.content.Context;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class soa extends roa {
    public final /* synthetic */ toa H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public soa(toa toaVar, Context context, int i) {
        super(toaVar.e, context, i, false);
        this.H = toaVar;
    }

    @Override // roa, sc9
    public final void f() {
        super.f();
        toa toaVar = this.H;
        uoa uoaVar = toaVar.e;
        int i = toaVar.a;
        int[] iArr = uoa.v2;
        pna R = uoaVar.R(i);
        if (R != null && R.n.getVisibility() == 0) {
            toaVar.d.f();
        }
        if (R != null) {
            lma lmaVar = R.w;
            qbb qbbVar = this.s;
            lmaVar.e(qbbVar != null && (qbbVar.k() || (uoaVar.f0() && this.s.g() > 0)), true);
        }
    }
}
