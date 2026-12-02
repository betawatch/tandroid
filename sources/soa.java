// default package

import android.content.Context;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
        int[] iArr = uoa.t2;
        ona P = uoaVar.P(i);
        if (P != null && P.n.getVisibility() == 0) {
            toaVar.d.f();
        }
        if (P != null) {
            kma kmaVar = P.w;
            qbb qbbVar = this.s;
            kmaVar.e(qbbVar != null && (qbbVar.k() || (uoaVar.d0() && this.s.g() > 0)), true);
        }
    }
}
