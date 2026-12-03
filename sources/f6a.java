// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class f6a extends hq8 {
    public final /* synthetic */ g6a N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f6a(g6a g6aVar, Context context) {
        super(2, null, context);
        this.N = g6aVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        g6a g6aVar = this.N;
        if (g6aVar.getParent() instanceof View) {
            ((View) g6aVar.getParent()).invalidate();
        }
    }
}
