// default package

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class fz1 extends ed7 {
    public final /* synthetic */ ayc E0;
    public final /* synthetic */ ChatActivityEnterView F0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fz1(ChatActivityEnterView chatActivityEnterView, Context context, cyb cybVar, ayc aycVar) {
        super(context, cybVar);
        this.F0 = chatActivityEnterView;
        this.E0 = aycVar;
    }

    @Override // ed7
    public final void m(long j) {
        this.F0.setEffectId(j);
        ayc aycVar = this.E0;
        if (aycVar != null) {
            aycVar.invalidate();
        }
    }
}
