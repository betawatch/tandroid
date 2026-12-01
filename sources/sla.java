// default package

import android.content.Context;
import org.telegram.ui.Components.ClippingImageView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class sla extends ClippingImageView {
    public final /* synthetic */ jla S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sla(Context context, jla jlaVar) {
        super(context);
        this.S = jlaVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.S.invalidate();
    }
}
