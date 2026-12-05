// default package

import android.content.Context;
import org.telegram.ui.Components.ClippingImageView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class qna extends ClippingImageView {
    public final /* synthetic */ hna S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qna(Context context, hna hnaVar) {
        super(context);
        this.S = hnaVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.S.invalidate();
    }
}
