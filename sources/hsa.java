// default package

import android.content.Context;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class hsa extends ScrollSlidingTextTabStrip {
    public final /* synthetic */ kua r0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hsa(kua kuaVar, Context context, k0c k0cVar) {
        super(context, k0cVar);
        this.r0 = kuaVar;
    }

    @Override // org.telegram.ui.Components.ScrollSlidingTextTabStrip
    public final int f(int i) {
        return this.r0.i1(i);
    }
}
