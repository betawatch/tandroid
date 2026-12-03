// default package

import android.content.Context;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class pma extends ScrollSlidingTextTabStrip {
    public final /* synthetic */ toa q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pma(toa toaVar, Context context, rtb rtbVar) {
        super(context, rtbVar);
        this.q0 = toaVar;
    }

    @Override // org.telegram.ui.Components.ScrollSlidingTextTabStrip
    public final int e(int i) {
        return this.q0.c1(i);
    }
}
