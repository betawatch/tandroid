// default package

import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class k75 extends pm {
    public final /* synthetic */ l75 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k75(l75 l75Var, View view, int i) {
        super(i, view);
        this.Q = l75Var;
    }

    @Override // pm, zm
    public final void invalidate() {
        super.invalidate();
        Drawable drawable = this.Q;
        if (drawable.getCallback() != null) {
            drawable.getCallback().invalidateDrawable(drawable);
        }
    }
}
