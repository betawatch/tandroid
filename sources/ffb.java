// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class ffb extends pe6 {
    public final /* synthetic */ gfb S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ffb(gfb gfbVar, Context context, float f) {
        super(context, f);
        this.S = gfbVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        View view = this.S.c;
        if (view != null) {
            view.invalidate();
        }
    }
}
