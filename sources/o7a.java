// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class o7a extends rr8 {
    public final /* synthetic */ p7a N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o7a(p7a p7aVar, Context context) {
        super(2, null, context);
        this.N = p7aVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        p7a p7aVar = this.N;
        if (p7aVar.getParent() instanceof View) {
            ((View) p7aVar.getParent()).invalidate();
        }
    }
}
