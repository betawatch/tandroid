// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class bgb extends tpa {
    public final /* synthetic */ ngb Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bgb(ngb ngbVar, Context context, String str, String str2, k0c k0cVar) {
        super(context, null, str, false, str2, false, k0cVar);
        this.Q2 = ngbVar;
    }

    @Override // tpa, ry0
    public final void E() {
        super.E();
        e eVar = this.Q2.B1;
        if (eVar instanceof zv1) {
            bm.Z2(eVar.getParentActivity(), eVar.getClassGuid());
            if (((zv1) eVar).b0.getVisibility() == 0) {
                eVar.getFragmentView().requestLayout();
            }
        }
    }

    @Override // tpa
    public final void H0(kp6 kp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            bm.h3(new b29(this, kp6Var, i, (byte) 21), 100L);
        }
    }
}
