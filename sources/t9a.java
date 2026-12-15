// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class t9a extends wt8 {
    public final /* synthetic */ u9a N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t9a(u9a u9aVar, Context context) {
        super(2, null, context);
        this.N = u9aVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        u9a u9aVar = this.N;
        if (u9aVar.getParent() instanceof View) {
            ((View) u9aVar.getParent()).invalidate();
        }
    }
}
