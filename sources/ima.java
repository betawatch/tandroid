// default package

import android.content.Context;
import org.telegram.ui.Components.ClippingImageView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ima extends ClippingImageView {
    public final /* synthetic */ zla S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ima(Context context, zla zlaVar) {
        super(context);
        this.S = zlaVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.S.invalidate();
    }
}
