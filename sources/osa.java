// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class osa extends nsa {
    public final /* synthetic */ psa H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public osa(psa psaVar, Context context, int i) {
        super(psaVar.e, context, i, false);
        this.H = psaVar;
    }

    @Override // nsa, ig9
    public final void f() {
        super.f();
        psa psaVar = this.H;
        qsa qsaVar = psaVar.e;
        int i = psaVar.a;
        int[] iArr = qsa.y2;
        kra R = qsaVar.R(i);
        if (R != null && R.n.getVisibility() == 0) {
            psaVar.d.f();
        }
        if (R != null) {
            fqa fqaVar = R.w;
            ufb ufbVar = this.s;
            fqaVar.e(ufbVar != null && (ufbVar.k() || (qsaVar.f0() && this.s.g() > 0)), true);
        }
    }
}
