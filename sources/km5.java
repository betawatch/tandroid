// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.ActionBarLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class km5 extends ActionBarLayout {
    public final /* synthetic */ zg0 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public km5(Activity activity, zg0 zg0Var) {
        super(activity, false);
        this.z1 = zg0Var;
    }

    @Override // org.telegram.ui.ActionBar.ActionBarLayout, qm5
    public final my0 getBottomSheet() {
        return ((my0[]) this.z1.b)[0];
    }
}
