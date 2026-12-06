// default package

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class m15 extends hm {
    public final /* synthetic */ n15 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m15(n15 n15Var, ViewGroup viewGroup, int i) {
        super(i, viewGroup);
        this.N = n15Var;
    }

    @Override // hm, rm
    public final void invalidate() {
        super.invalidate();
        Drawable drawable = this.N;
        if (drawable.getCallback() != null) {
            drawable.getCallback().invalidateDrawable(drawable);
        }
    }
}
