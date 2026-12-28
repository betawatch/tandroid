// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.ActionBarLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class dr5 extends ActionBarLayout {
    public final /* synthetic */ ag0 C1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dr5(Activity activity, ag0 ag0Var) {
        super(activity, false);
        this.C1 = ag0Var;
    }

    @Override // org.telegram.ui.ActionBar.ActionBarLayout, jr5
    public final dz0 getBottomSheet() {
        return ((dz0[]) this.C1.b)[0];
    }
}
