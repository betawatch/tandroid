// default package

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class az1 extends eb7 {
    public final /* synthetic */ dvc E0;
    public final /* synthetic */ ChatActivityEnterView F0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public az1(ChatActivityEnterView chatActivityEnterView, Context context, hvb hvbVar, dvc dvcVar) {
        super(context, hvbVar);
        this.F0 = chatActivityEnterView;
        this.E0 = dvcVar;
    }

    @Override // eb7
    public final void m(long j) {
        this.F0.setEffectId(j);
        dvc dvcVar = this.E0;
        if (dvcVar != null) {
            dvcVar.invalidate();
        }
    }
}
