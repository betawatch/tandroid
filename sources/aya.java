// default package

import android.content.Context;
import org.telegram.ui.Components.ClippingImageView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class aya extends ClippingImageView {
    public final /* synthetic */ txa V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aya(Context context, txa txaVar) {
        super(context);
        this.V = txaVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.V.invalidate();
    }
}
