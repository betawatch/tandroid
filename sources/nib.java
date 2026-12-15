// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class nib extends yc6 {
    public final /* synthetic */ pib u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nib(pib pibVar, Context context, float f) {
        super(context, f);
        this.u0 = pibVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        this.u0.d.invalidate();
        super.invalidate();
    }
}
