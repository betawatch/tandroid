// default package

import android.content.Context;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
