// default package

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class q25 extends nm {
    public final /* synthetic */ r25 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q25(r25 r25Var, ViewGroup viewGroup, int i) {
        super(i, viewGroup);
        this.N = r25Var;
    }

    @Override // nm, xm
    public final void invalidate() {
        super.invalidate();
        Drawable drawable = this.N;
        if (drawable.getCallback() != null) {
            drawable.getCallback().invalidateDrawable(drawable);
        }
    }
}
