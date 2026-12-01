// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class h9b extends ija {
    public final /* synthetic */ t9b Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h9b(t9b t9bVar, Context context, String str, String str2, ysb ysbVar) {
        super(context, null, str, false, str2, false, ysbVar);
        this.Q2 = t9bVar;
    }

    @Override // ija, yx0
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

    @Override // ija
    public final void G0(gl6 gl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            gl.e3(new q79(this, gl6Var, i, (byte) 18), 100L);
        }
    }
}
