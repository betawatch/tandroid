// default package

import android.content.Context;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
