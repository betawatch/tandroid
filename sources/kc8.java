// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class kc8 extends a {
    public final /* synthetic */ qc8 I1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kc8(qc8 qc8Var, Activity activity) {
        super(activity, null);
        this.I1 = qc8Var;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        super.setAlpha(f);
        this.I1.b.invalidate();
    }
}
