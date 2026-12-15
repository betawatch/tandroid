// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class deb extends tna {
    public final /* synthetic */ peb Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public deb(peb pebVar, Context context, String str, String str2, yxb yxbVar) {
        super(context, null, str, false, str2, false, yxbVar);
        this.Q2 = pebVar;
    }

    @Override // tna, vy0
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

    @Override // tna
    public final void G0(to6 to6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            bm.g3(new iy8(this, to6Var, i, (byte) 22), 100L);
        }
    }
}
