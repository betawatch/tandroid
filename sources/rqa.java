// default package

import android.content.Context;
import org.telegram.ui.Components.ClippingImageView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class rqa extends ClippingImageView {
    public final /* synthetic */ kqa V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rqa(Context context, kqa kqaVar) {
        super(context);
        this.V = kqaVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.V.invalidate();
    }
}
