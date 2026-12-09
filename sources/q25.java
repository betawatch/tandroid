// default package

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class q25 extends om {
    public final /* synthetic */ r25 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q25(r25 r25Var, ViewGroup viewGroup, int i) {
        super(i, viewGroup);
        this.N = r25Var;
    }

    @Override // om, ym
    public final void invalidate() {
        super.invalidate();
        Drawable drawable = this.N;
        if (drawable.getCallback() != null) {
            drawable.getCallback().invalidateDrawable(drawable);
        }
    }
}
