// default package

import android.content.Context;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class pza extends ScrollSlidingTextTabStrip {
    public final /* synthetic */ s1b u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pza(s1b s1bVar, Context context, krd krdVar) {
        super(context, krdVar);
        this.u0 = s1bVar;
    }

    @Override // org.telegram.ui.Components.ScrollSlidingTextTabStrip
    public final int f(int i) {
        return this.u0.i1(i);
    }
}
