// default package

import android.content.Context;
import org.telegram.ui.Components.ClippingImageView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class fqa extends ClippingImageView {
    public final /* synthetic */ wpa S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fqa(Context context, wpa wpaVar) {
        super(context);
        this.S = wpaVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.S.invalidate();
    }
}
