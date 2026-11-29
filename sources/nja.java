// default package

import android.content.Context;
import org.telegram.ui.Components.ClippingImageView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class nja extends ClippingImageView {
    public final /* synthetic */ eja S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nja(Context context, eja ejaVar) {
        super(context);
        this.S = ejaVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.S.invalidate();
    }
}
