// default package

import android.content.Context;
import org.telegram.ui.Components.ClippingImageView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class dka extends ClippingImageView {
    public final /* synthetic */ yja V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dka(Context context, yja yjaVar) {
        super(context);
        this.V = yjaVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.V.invalidate();
    }
}
