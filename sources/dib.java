// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class dib extends vc6 {
    public final /* synthetic */ fib u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dib(fib fibVar, Context context, float f) {
        super(context, f);
        this.u0 = fibVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        this.u0.d.invalidate();
        super.invalidate();
    }
}
