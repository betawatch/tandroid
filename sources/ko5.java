// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.ActionBarLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ko5 extends ActionBarLayout {
    public final /* synthetic */ m0 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ko5(Activity activity, m0 m0Var) {
        super(activity, false);
        this.z1 = m0Var;
    }

    @Override // org.telegram.ui.ActionBar.ActionBarLayout, qo5
    public final ky0 getBottomSheet() {
        return ((ky0[]) this.z1.b)[0];
    }
}
