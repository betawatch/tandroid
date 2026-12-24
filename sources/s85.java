// default package

import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class s85 extends pn {
    public final /* synthetic */ t85 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s85(t85 t85Var, View view, int i) {
        super(i, view);
        this.Q = t85Var;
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
