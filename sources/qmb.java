// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class qmb extends ek6 {
    public final /* synthetic */ rmb S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qmb(rmb rmbVar, Context context, float f) {
        super(context, f);
        this.S = rmbVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        View view = this.S.c;
        if (view != null) {
            view.invalidate();
        }
    }
}
