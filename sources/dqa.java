// default package

import android.content.Context;
import org.telegram.ui.Components.ClippingImageView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class dqa extends ClippingImageView {
    public final /* synthetic */ upa S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dqa(Context context, upa upaVar) {
        super(context);
        this.S = upaVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.S.invalidate();
    }
}
