// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class psa extends osa {
    public final /* synthetic */ qsa H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public psa(qsa qsaVar, Context context, int i) {
        super(qsaVar.e, context, i, false);
        this.H = qsaVar;
    }

    @Override // osa, jg9
    public final void f() {
        super.f();
        qsa qsaVar = this.H;
        rsa rsaVar = qsaVar.e;
        int i = qsaVar.a;
        int[] iArr = rsa.y2;
        lra R = rsaVar.R(i);
        if (R != null && R.n.getVisibility() == 0) {
            qsaVar.d.f();
        }
        if (R != null) {
            gqa gqaVar = R.w;
            vfb vfbVar = this.s;
            gqaVar.e(vfbVar != null && (vfbVar.k() || (rsaVar.f0() && this.s.g() > 0)), true);
        }
    }
}
