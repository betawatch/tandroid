// default package

import android.content.Context;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class bma extends ScrollSlidingTextTabStrip {
    public final /* synthetic */ eoa q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bma(eoa eoaVar, Context context, ysb ysbVar) {
        super(context, ysbVar);
        this.q0 = eoaVar;
    }

    @Override // org.telegram.ui.Components.ScrollSlidingTextTabStrip
    public final int e(int i) {
        return this.q0.c1(i);
    }
}
