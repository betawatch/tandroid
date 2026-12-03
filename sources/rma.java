// default package

import android.content.Context;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class rma extends ScrollSlidingTextTabStrip {
    public final /* synthetic */ uoa q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rma(uoa uoaVar, Context context, stb stbVar) {
        super(context, stbVar);
        this.q0 = uoaVar;
    }

    @Override // org.telegram.ui.Components.ScrollSlidingTextTabStrip
    public final int e(int i) {
        return this.q0.g1(i);
    }
}
