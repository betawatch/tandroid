// default package

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class t02 extends hj7 {
    public final /* synthetic */ mse H0;
    public final /* synthetic */ ChatActivityEnterView I0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t02(ChatActivityEnterView chatActivityEnterView, Context context, bqd bqdVar, mse mseVar) {
        super(context, bqdVar);
        this.I0 = chatActivityEnterView;
        this.H0 = mseVar;
    }

    @Override // hj7
    public final void m(long j) {
        this.I0.setEffectId(j);
        mse mseVar = this.H0;
        if (mseVar != null) {
            mseVar.invalidate();
        }
    }
}
