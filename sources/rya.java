// default package

import android.content.Context;
import org.telegram.ui.Components.ClippingImageView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class rya extends ClippingImageView {
    public final /* synthetic */ kya V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rya(Context context, kya kyaVar) {
        super(context);
        this.V = kyaVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.V.invalidate();
    }
}
