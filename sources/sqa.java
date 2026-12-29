// default package

import android.content.Context;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class sqa extends ScrollSlidingTextTabStrip {
    public final /* synthetic */ nsa u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sqa(nsa nsaVar, Context context, ule uleVar) {
        super(context, uleVar);
        this.u0 = nsaVar;
    }

    @Override // org.telegram.ui.Components.ScrollSlidingTextTabStrip
    public final int f(int i) {
        return this.u0.j1(i);
    }
}
