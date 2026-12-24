// default package

import android.content.Context;
import org.telegram.ui.Components.ClippingImageView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
