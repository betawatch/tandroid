// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class g6a extends iq8 {
    public final /* synthetic */ h6a N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g6a(h6a h6aVar, Context context) {
        super(2, null, context);
        this.N = h6aVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        h6a h6aVar = this.N;
        if (h6aVar.getParent() instanceof View) {
            ((View) h6aVar.getParent()).invalidate();
        }
    }
}
