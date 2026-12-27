// default package

import android.content.Context;
import org.telegram.ui.Components.ClippingImageView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class iza extends ClippingImageView {
    public final /* synthetic */ bza V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iza(Context context, bza bzaVar) {
        super(context);
        this.V = bzaVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.V.invalidate();
    }
}
