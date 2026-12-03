// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class jib extends lh6 {
    public final /* synthetic */ kib S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jib(kib kibVar, Context context, float f) {
        super(context, f);
        this.S = kibVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        View view = this.S.c;
        if (view != null) {
            view.invalidate();
        }
    }
}
