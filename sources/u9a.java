// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class u9a extends xt8 {
    public final /* synthetic */ v9a N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u9a(v9a v9aVar, Context context) {
        super(2, null, context);
        this.N = v9aVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        v9a v9aVar = this.N;
        if (v9aVar.getParent() instanceof View) {
            ((View) v9aVar.getParent()).invalidate();
        }
    }
}
