// default package

import android.content.Context;
import org.telegram.ui.Components.ClippingImageView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class sla extends ClippingImageView {
    public final /* synthetic */ jla S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sla(Context context, jla jlaVar) {
        super(context);
        this.S = jlaVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.S.invalidate();
    }
}
