// default package

import android.content.Context;
import org.telegram.ui.Components.ClippingImageView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ima extends ClippingImageView {
    public final /* synthetic */ zla S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ima(Context context, zla zlaVar) {
        super(context);
        this.S = zlaVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.S.invalidate();
    }
}
