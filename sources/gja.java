// default package

import android.content.Context;
import org.telegram.ui.Components.ClippingImageView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class gja extends ClippingImageView {
    public final /* synthetic */ xia S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gja(Context context, xia xiaVar) {
        super(context);
        this.S = xiaVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.S.invalidate();
    }
}
