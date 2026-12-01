// default package

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class ny1 extends aa7 {
    public final /* synthetic */ rsc E0;
    public final /* synthetic */ ChatActivityEnterView F0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ny1(ChatActivityEnterView chatActivityEnterView, Context context, ysb ysbVar, rsc rscVar) {
        super(context, ysbVar);
        this.F0 = chatActivityEnterView;
        this.E0 = rscVar;
    }

    @Override // aa7
    public final void m(long j) {
        this.F0.setEffectId(j);
        rsc rscVar = this.E0;
        if (rscVar != null) {
            rscVar.invalidate();
        }
    }
}
