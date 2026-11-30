// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class j98 extends a {
    public final /* synthetic */ p98 H1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j98(p98 p98Var, Activity activity) {
        super(activity, null);
        this.H1 = p98Var;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        super.setAlpha(f);
        this.H1.b.invalidate();
    }
}
