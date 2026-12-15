// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class lsa extends ksa {
    public final /* synthetic */ msa H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lsa(msa msaVar, Context context, int i) {
        super(msaVar.e, context, i, false);
        this.H = msaVar;
    }

    @Override // ksa, fg9
    public final void f() {
        super.f();
        msa msaVar = this.H;
        nsa nsaVar = msaVar.e;
        int i = msaVar.a;
        int[] iArr = nsa.y2;
        gra R = nsaVar.R(i);
        if (R != null && R.n.getVisibility() == 0) {
            msaVar.d.f();
        }
        if (R != null) {
            cqa cqaVar = R.w;
            rfb rfbVar = this.s;
            cqaVar.e(rfbVar != null && (rfbVar.k() || (nsaVar.f0() && this.s.g() > 0)), true);
        }
    }
}
