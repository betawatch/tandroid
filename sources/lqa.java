// default package

import android.content.Context;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class lqa extends ScrollSlidingTextTabStrip {
    public final /* synthetic */ qsa r0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lqa(qsa qsaVar, Context context, yxb yxbVar) {
        super(context, yxbVar);
        this.r0 = qsaVar;
    }

    @Override // org.telegram.ui.Components.ScrollSlidingTextTabStrip
    public final int f(int i) {
        return this.r0.g1(i);
    }
}
