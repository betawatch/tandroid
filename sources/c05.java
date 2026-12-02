// default package

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class c05 extends tl {
    public final /* synthetic */ d05 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c05(d05 d05Var, ViewGroup viewGroup, int i) {
        super(i, viewGroup);
        this.N = d05Var;
    }

    @Override // tl, dm
    public final void invalidate() {
        super.invalidate();
        Drawable drawable = this.N;
        if (drawable.getCallback() != null) {
            drawable.getCallback().invalidateDrawable(drawable);
        }
    }
}
