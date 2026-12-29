// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class aeb extends noa {
    public final /* synthetic */ meb T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aeb(meb mebVar, Context context, String str, String str2, ule uleVar) {
        super(context, null, str, false, str2, false, uleVar);
        this.T2 = mebVar;
    }

    @Override // noa, dz0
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

    @Override // noa
    public final void H0(sp6 sp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            nm.i3(new n19(this, sp6Var, i, (byte) 21), 100L);
        }
    }
}
