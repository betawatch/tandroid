// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class geb extends wna {
    public final /* synthetic */ seb Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public geb(seb sebVar, Context context, String str, String str2, cyb cybVar) {
        super(context, null, str, false, str2, false, cybVar);
        this.Q2 = sebVar;
    }

    @Override // wna, vy0
    public final void F() {
        super.F();
        e eVar = this.Q2.B1;
        if (eVar instanceof gw1) {
            bm.Y2(eVar.getParentActivity(), eVar.getClassGuid());
            if (((gw1) eVar).a0.getVisibility() == 0) {
                eVar.getFragmentView().requestLayout();
            }
        }
    }

    @Override // wna
    public final void G0(wo6 wo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            bm.g3(new ly8(this, wo6Var, i, (byte) 22), 100L);
        }
    }
}
