// default package

import android.content.Context;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class iqa extends ScrollSlidingTextTabStrip {
    public final /* synthetic */ nsa r0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iqa(nsa nsaVar, Context context, rxb rxbVar) {
        super(context, rxbVar);
        this.r0 = nsaVar;
    }

    @Override // org.telegram.ui.Components.ScrollSlidingTextTabStrip
    public final int f(int i) {
        return this.r0.g1(i);
    }
}
