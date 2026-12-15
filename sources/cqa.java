// default package

import android.content.Context;
import org.telegram.ui.Components.ClippingImageView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class cqa extends ClippingImageView {
    public final /* synthetic */ tpa S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cqa(Context context, tpa tpaVar) {
        super(context);
        this.S = tpaVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.S.invalidate();
    }
}
