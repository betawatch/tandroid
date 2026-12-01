// default package

import android.content.Context;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class bma extends ScrollSlidingTextTabStrip {
    public final /* synthetic */ foa q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bma(foa foaVar, Context context, atb atbVar) {
        super(context, atbVar);
        this.q0 = foaVar;
    }

    @Override // org.telegram.ui.Components.ScrollSlidingTextTabStrip
    public final int e(int i) {
        return this.q0.c1(i);
    }
}
