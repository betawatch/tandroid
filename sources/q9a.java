// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class q9a extends tt8 {
    public final /* synthetic */ r9a N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q9a(r9a r9aVar, Context context) {
        super(2, null, context);
        this.N = r9aVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        r9a r9aVar = this.N;
        if (r9aVar.getParent() instanceof View) {
            ((View) r9aVar.getParent()).invalidate();
        }
    }
}
