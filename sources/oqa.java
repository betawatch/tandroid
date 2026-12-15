// default package

import android.content.Context;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class oqa extends ScrollSlidingTextTabStrip {
    public final /* synthetic */ tsa r0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oqa(tsa tsaVar, Context context, cyb cybVar) {
        super(context, cybVar);
        this.r0 = tsaVar;
    }

    @Override // org.telegram.ui.Components.ScrollSlidingTextTabStrip
    public final int f(int i) {
        return this.r0.g1(i);
    }
}
