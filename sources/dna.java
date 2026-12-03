// default package

import android.content.Context;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
