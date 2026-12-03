// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class bab extends zja {
    public final /* synthetic */ nab Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bab(nab nabVar, Context context, String str, String str2, stb stbVar) {
        super(context, null, str, false, str2, false, stbVar);
        this.Q2 = nabVar;
    }

    @Override // zja, ly0
    public final void E() {
        super.E();
        e eVar = this.Q2.B1;
        if (eVar instanceof cw1) {
            pl.X2(eVar.getParentActivity(), eVar.getClassGuid());
            if (((cw1) eVar).a0.getVisibility() == 0) {
                eVar.getFragmentView().requestLayout();
            }
        }
    }

    @Override // zja
    public final void G0(bm6 bm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            pl.f3(new q49(this, bm6Var, i, (byte) 19), 100L);
        }
    }
}
