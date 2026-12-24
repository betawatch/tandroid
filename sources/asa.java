// default package

import android.content.Context;
import org.telegram.ui.Components.ClippingImageView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class asa extends ClippingImageView {
    public final /* synthetic */ tra S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public asa(Context context, tra traVar) {
        super(context);
        this.S = traVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.S.invalidate();
    }
}
