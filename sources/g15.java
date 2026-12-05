// default package

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class g15 extends cm {
    public final /* synthetic */ h15 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g15(h15 h15Var, ViewGroup viewGroup, int i) {
        super(i, viewGroup);
        this.N = h15Var;
    }

    @Override // cm, mm
    public final void invalidate() {
        super.invalidate();
        Drawable drawable = this.N;
        if (drawable.getCallback() != null) {
            drawable.getCallback().invalidateDrawable(drawable);
        }
    }
}
