// default package

import android.content.Context;
import org.telegram.ui.Components.ClippingImageView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
