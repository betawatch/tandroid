// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ncb extends gma {
    public final /* synthetic */ adb Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ncb(adb adbVar, Context context, String str, String str2, ewb ewbVar) {
        super(context, null, str, false, str2, false, ewbVar);
        this.Q2 = adbVar;
    }

    @Override // gma, vy0
    public final void E() {
        super.E();
        e eVar = this.Q2.B1;
        if (eVar instanceof hw1) {
            am.Y2(eVar.getParentActivity(), eVar.getClassGuid());
            if (((hw1) eVar).a0.getVisibility() == 0) {
                eVar.getFragmentView().requestLayout();
            }
        }
    }

    @Override // gma
    public final void G0(vn6 vn6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            am.g3(new hz8(this, vn6Var, i, (byte) 21), 100L);
        }
    }
}
