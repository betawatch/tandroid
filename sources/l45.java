// default package

import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class l45 extends an {
    public final /* synthetic */ m45 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l45(m45 m45Var, View view, int i) {
        super(i, view);
        this.Q = m45Var;
    }

    @Override // an, kn
    public final void invalidate() {
        super.invalidate();
        Drawable drawable = this.Q;
        if (drawable.getCallback() != null) {
            drawable.getCallback().invalidateDrawable(drawable);
        }
    }
}
