// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class d7b extends dha {
    public final /* synthetic */ p7b U2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7b(p7b p7bVar, Context context, String str, String str2, wqb wqbVar) {
        super(context, null, str, false, str2, false, wqbVar);
        this.U2 = p7bVar;
    }

    @Override // dha, my0
    public final void H() {
        super.H();
        e eVar = this.U2.F1;
        if (eVar instanceof zv1) {
            hm.V2(eVar.getParentActivity(), eVar.getClassGuid());
            if (((zv1) eVar).a0.getVisibility() == 0) {
                eVar.getFragmentView().requestLayout();
            }
        }
    }

    @Override // dha
    public final void M0(zj6 zj6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            hm.d3(new p59(this, zj6Var, i, (byte) 18), 100L);
        }
    }
}
