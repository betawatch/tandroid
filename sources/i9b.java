// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class i9b extends jja {
    public final /* synthetic */ u9b Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i9b(u9b u9bVar, Context context, String str, String str2, atb atbVar) {
        super(context, null, str, false, str2, false, atbVar);
        this.Q2 = u9bVar;
    }

    @Override // jja, yx0
    public final void F() {
        super.F();
        e eVar = this.Q2.B1;
        if (eVar instanceof ov1) {
            gl.W2(eVar.getParentActivity(), eVar.getClassGuid());
            if (((ov1) eVar).a0.getVisibility() == 0) {
                eVar.getFragmentView().requestLayout();
            }
        }
    }

    @Override // jja
    public final void G0(fl6 fl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            gl.e3(new z39(this, fl6Var, i, (byte) 19), 100L);
        }
    }
}
