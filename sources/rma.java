// default package

import android.content.Context;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
