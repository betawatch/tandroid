// default package

import android.content.Context;
import org.telegram.ui.Components.ClippingImageView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
