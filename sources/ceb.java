// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ceb extends ea6 {
    public final /* synthetic */ eeb u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ceb(eeb eebVar, Context context, float f) {
        super(context, f);
        this.u0 = eebVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        this.u0.d.invalidate();
        super.invalidate();
    }
}
