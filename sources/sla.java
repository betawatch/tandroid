// default package

import android.content.Context;
import org.telegram.ui.Components.ClippingImageView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
