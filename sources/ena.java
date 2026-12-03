// default package

import android.content.Context;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ena extends roa {
    public final /* synthetic */ uoa H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ena(uoa uoaVar, Context context) {
        super(uoaVar, context, 0, false);
        this.H = uoaVar;
    }

    @Override // roa, sc9
    public final void f() {
        super.f();
        uoa uoaVar = this.H;
        pna R = uoaVar.R(8);
        if (R != null && R.n.getVisibility() == 0) {
            uoaVar.g0.f();
        }
        if (R != null) {
            lma lmaVar = R.w;
            qbb qbbVar = this.s;
            lmaVar.e(qbbVar != null && (qbbVar.k() || (uoaVar.f0() && this.s.g() > 0)), true);
        }
    }
}
