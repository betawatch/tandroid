// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qmb extends bwa {
    public final /* synthetic */ cnb T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qmb(cnb cnbVar, Context context, String str, String str2, bqd bqdVar) {
        super(context, null, str, false, str2, false, bqdVar);
        this.T2 = cnbVar;
    }

    @Override // bwa, d01
    public final void C() {
        super.C();
        e eVar = this.T2.E1;
        if (eVar instanceof qx1) {
            an.a3(eVar.getParentActivity(), eVar.getClassGuid());
            if (((qx1) eVar).e0.getVisibility() == 0) {
                eVar.getFragmentView().requestLayout();
            }
        }
    }

    @Override // bwa
    public final void H0(dv6 dv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            an.i3(new q79(this, dv6Var, i, (byte) 23), 100L);
        }
    }
}
