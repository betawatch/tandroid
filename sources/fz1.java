// default package

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class fz1 extends bd7 {
    public final /* synthetic */ vxc E0;
    public final /* synthetic */ ChatActivityEnterView F0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fz1(ChatActivityEnterView chatActivityEnterView, Context context, yxb yxbVar, vxc vxcVar) {
        super(context, yxbVar);
        this.F0 = chatActivityEnterView;
        this.E0 = vxcVar;
    }

    @Override // bd7
    public final void m(long j) {
        this.F0.setEffectId(j);
        vxc vxcVar = this.E0;
        if (vxcVar != null) {
            vxcVar.invalidate();
        }
    }
}
