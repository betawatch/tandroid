// default package

import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class m45 extends an {
    public final /* synthetic */ n45 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m45(n45 n45Var, View view, int i) {
        super(i, view);
        this.Q = n45Var;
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
