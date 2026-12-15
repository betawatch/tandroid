// default package

import android.content.Context;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class mqa extends ScrollSlidingTextTabStrip {
    public final /* synthetic */ rsa r0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mqa(rsa rsaVar, Context context, ayb aybVar) {
        super(context, aybVar);
        this.r0 = rsaVar;
    }

    @Override // org.telegram.ui.Components.ScrollSlidingTextTabStrip
    public final int f(int i) {
        return this.r0.g1(i);
    }
}
