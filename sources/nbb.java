// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class nbb extends fla {
    public final /* synthetic */ zbb Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nbb(zbb zbbVar, Context context, String str, String str2, hvb hvbVar) {
        super(context, null, str, false, str2, false, hvbVar);
        this.Q2 = zbbVar;
    }

    @Override // fla, ly0
    public final void E() {
        super.E();
        e eVar = this.Q2.B1;
        if (eVar instanceof bw1) {
            pl.X2(eVar.getParentActivity(), eVar.getClassGuid());
            if (((bw1) eVar).a0.getVisibility() == 0) {
                eVar.getFragmentView().requestLayout();
            }
        }
    }

    @Override // fla
    public final void G0(lm6 lm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            pl.f3(new a69(this, lm6Var, i, (byte) 19), 100L);
        }
    }
}
