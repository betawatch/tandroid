// default package

import android.content.Context;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qya extends ScrollSlidingTextTabStrip {
    public final /* synthetic */ t0b u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qya(t0b t0bVar, Context context, bqd bqdVar) {
        super(context, bqdVar);
        this.u0 = t0bVar;
    }

    @Override // org.telegram.ui.Components.ScrollSlidingTextTabStrip
    public final int f(int i) {
        return this.u0.i1(i);
    }
}
