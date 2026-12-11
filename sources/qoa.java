// default package

import android.content.Context;
import org.telegram.ui.Components.ClippingImageView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class qoa extends ClippingImageView {
    public final /* synthetic */ hoa S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qoa(Context context, hoa hoaVar) {
        super(context);
        this.S = hoaVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.S.invalidate();
    }
}
