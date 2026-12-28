// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class hcb extends rma {
    public final /* synthetic */ tcb T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hcb(tcb tcbVar, Context context, String str, String str2, wie wieVar) {
        super(context, null, str, false, str2, false, wieVar);
        this.T2 = tcbVar;
    }

    @Override // rma, dz0
    public final void C() {
        super.C();
        e eVar = this.T2.E1;
        if (eVar instanceof yv1) {
            nm.a3(eVar.getParentActivity(), eVar.getClassGuid());
            if (((yv1) eVar).e0.getVisibility() == 0) {
                eVar.getFragmentView().requestLayout();
            }
        }
    }

    @Override // rma
    public final void H0(xo6 xo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            nm.i3(new wz8(this, xo6Var, i, (byte) 23), 100L);
        }
    }
}
