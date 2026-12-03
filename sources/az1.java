// default package

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class az1 extends sa7 {
    public final /* synthetic */ ntc E0;
    public final /* synthetic */ ChatActivityEnterView F0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public az1(ChatActivityEnterView chatActivityEnterView, Context context, rtb rtbVar, ntc ntcVar) {
        super(context, rtbVar);
        this.F0 = chatActivityEnterView;
        this.E0 = ntcVar;
    }

    @Override // sa7
    public final void m(long j) {
        this.F0.setEffectId(j);
        ntc ntcVar = this.E0;
        if (ntcVar != null) {
            ntcVar.invalidate();
        }
    }
}
