// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ub8 extends a {
    public final /* synthetic */ ac8 I1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ub8(ac8 ac8Var, Activity activity) {
        super(activity, null);
        this.I1 = ac8Var;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        super.setAlpha(f);
        this.I1.b.invalidate();
    }
}
