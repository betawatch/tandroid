// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class bab extends zja {
    public final /* synthetic */ nab Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bab(nab nabVar, Context context, String str, String str2, stb stbVar) {
        super(context, null, str, false, str2, false, stbVar);
        this.Q2 = nabVar;
    }

    @Override // zja, ky0
    public final void E() {
        super.E();
        e eVar = this.Q2.B1;
        if (eVar instanceof bw1) {
            ol.W2(eVar.getParentActivity(), eVar.getClassGuid());
            if (((bw1) eVar).a0.getVisibility() == 0) {
                eVar.getFragmentView().requestLayout();
            }
        }
    }

    @Override // zja
    public final void G0(am6 am6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            ol.e3(new q49(this, am6Var, i, (byte) 19), 100L);
        }
    }
}
