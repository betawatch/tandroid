// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class kib extends xc6 {
    public final /* synthetic */ mib u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kib(mib mibVar, Context context, float f) {
        super(context, f);
        this.u0 = mibVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        this.u0.d.invalidate();
        super.invalidate();
    }
}
