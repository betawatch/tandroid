// default package

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class rsa extends qsa {
    public final /* synthetic */ ssa H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rsa(ssa ssaVar, Context context, int i) {
        super(ssaVar.e, context, i, false);
        this.H = ssaVar;
    }

    @Override // qsa, lg9
    public final void f() {
        super.f();
        ssa ssaVar = this.H;
        tsa tsaVar = ssaVar.e;
        int i = ssaVar.a;
        int[] iArr = tsa.y2;
        nra R = tsaVar.R(i);
        if (R != null && R.n.getVisibility() == 0) {
            ssaVar.d.f();
        }
        if (R != null) {
            iqa iqaVar = R.w;
            xfb xfbVar = this.s;
            iqaVar.e(xfbVar != null && (xfbVar.k() || (tsaVar.f0() && this.s.g() > 0)), true);
        }
    }
}
