// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class jdb extends l96 {
    public final /* synthetic */ ldb u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jdb(ldb ldbVar, Context context, float f) {
        super(context, f);
        this.u0 = ldbVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        this.u0.d.invalidate();
        super.invalidate();
    }
}
