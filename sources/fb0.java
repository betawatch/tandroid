// default package

import android.app.Activity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class fb0 extends nb0 {
    public final /* synthetic */ eb0 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fb0(ob0 ob0Var, Activity activity, eb0 eb0Var) {
        super(ob0Var, activity);
        this.H = eb0Var;
    }

    @Override // nb0, android.view.View
    public final void invalidate() {
        super.invalidate();
        this.H.invalidate();
    }
}
