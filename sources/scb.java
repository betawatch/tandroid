// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class scb extends nma {
    public final /* synthetic */ fdb Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public scb(fdb fdbVar, Context context, String str, String str2, iwb iwbVar) {
        super(context, null, str, false, str2, false, iwbVar);
        this.Q2 = fdbVar;
    }

    @Override // nma, vy0
    public final void F() {
        super.F();
        e eVar = this.Q2.B1;
        if (eVar instanceof kw1) {
            bm.Y2(eVar.getParentActivity(), eVar.getClassGuid());
            if (((kw1) eVar).a0.getVisibility() == 0) {
                eVar.getFragmentView().requestLayout();
            }
        }
    }

    @Override // nma
    public final void G0(wn6 wn6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            bm.g3(new qz8(this, wn6Var, i, (byte) 21), 100L);
        }
    }
}
