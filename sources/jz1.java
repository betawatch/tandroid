// default package

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class jz1 extends pc7 {
    public final /* synthetic */ dwc E0;
    public final /* synthetic */ ChatActivityEnterView F0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jz1(ChatActivityEnterView chatActivityEnterView, Context context, iwb iwbVar, dwc dwcVar) {
        super(context, iwbVar);
        this.F0 = chatActivityEnterView;
        this.E0 = dwcVar;
    }

    @Override // pc7
    public final void m(long j) {
        this.F0.setEffectId(j);
        dwc dwcVar = this.E0;
        if (dwcVar != null) {
            dwcVar.invalidate();
        }
    }
}
