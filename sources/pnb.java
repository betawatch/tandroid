// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class pnb extends bxa {
    public final /* synthetic */ bob T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pnb(bob bobVar, Context context, String str, String str2, krd krdVar) {
        super(context, null, str, false, str2, false, krdVar);
        this.T2 = bobVar;
    }

    @Override // bxa, d01
    public final void C() {
        super.C();
        e eVar = this.T2.E1;
        if (eVar instanceof rx1) {
            an.a3(eVar.getParentActivity(), eVar.getClassGuid());
            if (((rx1) eVar).e0.getVisibility() == 0) {
                eVar.getFragmentView().requestLayout();
            }
        }
    }

    @Override // bxa
    public final void H0(fv6 fv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            an.i3(new p89(this, fv6Var, i, (byte) 23), 100L);
        }
    }
}
