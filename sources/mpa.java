// default package

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class mpa extends qsa {
    public final /* synthetic */ tsa H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mpa(tsa tsaVar, Context context) {
        super(tsaVar, context, 0, true);
        this.H = tsaVar;
    }

    @Override // qsa, lg9
    public final void f() {
        super.f();
        tsa tsaVar = this.H;
        nra R = tsaVar.R(9);
        if (R != null && R.n.getVisibility() == 0) {
            tsaVar.i0.f();
        }
        if (R != null) {
            iqa iqaVar = R.w;
            xfb xfbVar = this.s;
            iqaVar.e(xfbVar != null && (xfbVar.k() || (tsaVar.f0() && this.s.g() > 0)), true);
        }
    }
}
