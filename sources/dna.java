// default package

import android.content.Context;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class dna extends roa {
    public final /* synthetic */ uoa H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dna(uoa uoaVar, Context context) {
        super(uoaVar, context, 0, false);
        this.H = uoaVar;
    }

    @Override // roa, sc9
    public final void f() {
        super.f();
        uoa uoaVar = this.H;
        ona P = uoaVar.P(8);
        if (P != null && P.n.getVisibility() == 0) {
            uoaVar.g0.f();
        }
        if (P != null) {
            kma kmaVar = P.w;
            qbb qbbVar = this.s;
            kmaVar.e(qbbVar != null && (qbbVar.k() || (uoaVar.d0() && this.s.g() > 0)), true);
        }
    }
}
