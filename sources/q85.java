// default package

import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class q85 extends pn {
    public final /* synthetic */ r85 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q85(r85 r85Var, View view, int i) {
        super(i, view);
        this.Q = r85Var;
    }

    @Override // pn, zn
    public final void invalidate() {
        super.invalidate();
        Drawable drawable = this.Q;
        if (drawable.getCallback() != null) {
            drawable.getCallback().invalidateDrawable(drawable);
        }
    }
}
