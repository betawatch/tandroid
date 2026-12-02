// default package

import android.content.Context;
import org.telegram.ui.Components.ClippingImageView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class hma extends ClippingImageView {
    public final /* synthetic */ yla S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hma(Context context, yla ylaVar) {
        super(context);
        this.S = ylaVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.S.invalidate();
    }
}
