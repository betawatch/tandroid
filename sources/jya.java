// default package

import android.content.Context;
import org.telegram.ui.Components.ClippingImageView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class jya extends ClippingImageView {
    public final /* synthetic */ cya V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jya(Context context, cya cyaVar) {
        super(context);
        this.V = cyaVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.V.invalidate();
    }
}
