// default package

import android.content.Context;
import org.telegram.ui.Components.ClippingImageView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class gma extends ClippingImageView {
    public final /* synthetic */ xla S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gma(Context context, xla xlaVar) {
        super(context);
        this.S = xlaVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.S.invalidate();
    }
}
