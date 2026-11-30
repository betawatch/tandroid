// default package

import android.content.Context;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class pja extends ScrollSlidingTextTabStrip {
    public final /* synthetic */ sla q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pja(sla slaVar, Context context, kqb kqbVar) {
        super(context, kqbVar);
        this.q0 = slaVar;
    }

    @Override // org.telegram.ui.Components.ScrollSlidingTextTabStrip
    public final int e(int i) {
        return this.q0.c1(i);
    }
}
