// default package

import android.content.Context;
import org.telegram.ui.Components.ClippingImageView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class mka extends ClippingImageView {
    public final /* synthetic */ dka S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mka(Context context, dka dkaVar) {
        super(context);
        this.S = dkaVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.S.invalidate();
    }
}
