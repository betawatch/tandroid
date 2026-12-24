// default package

import android.content.Context;
import org.telegram.ui.Components.ClippingImageView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class rza extends ClippingImageView {
    public final /* synthetic */ kza V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rza(Context context, kza kzaVar) {
        super(context);
        this.V = kzaVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.V.invalidate();
    }
}
