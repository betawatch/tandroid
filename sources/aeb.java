// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class aeb extends qna {
    public final /* synthetic */ meb Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aeb(meb mebVar, Context context, String str, String str2, rxb rxbVar) {
        super(context, null, str, false, str2, false, rxbVar);
        this.Q2 = mebVar;
    }

    @Override // qna, vy0
    public final void E() {
        super.E();
        e eVar = this.Q2.B1;
        if (eVar instanceof gw1) {
            bm.Y2(eVar.getParentActivity(), eVar.getClassGuid());
            if (((gw1) eVar).a0.getVisibility() == 0) {
                eVar.getFragmentView().requestLayout();
            }
        }
    }

    @Override // qna
    public final void G0(ro6 ro6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            bm.g3(new i09(this, ro6Var, i, (byte) 21), 100L);
        }
    }
}
