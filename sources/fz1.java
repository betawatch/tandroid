// default package

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class fz1 extends yc7 {
    public final /* synthetic */ nxc E0;
    public final /* synthetic */ ChatActivityEnterView F0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fz1(ChatActivityEnterView chatActivityEnterView, Context context, rxb rxbVar, nxc nxcVar) {
        super(context, rxbVar);
        this.F0 = chatActivityEnterView;
        this.E0 = nxcVar;
    }

    @Override // yc7
    public final void m(long j) {
        this.F0.setEffectId(j);
        nxc nxcVar = this.E0;
        if (nxcVar != null) {
            nxcVar.invalidate();
        }
    }
}
