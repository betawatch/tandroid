// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.ActionBarLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class sw5 extends ActionBarLayout {
    public final /* synthetic */ tg0 C1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sw5(Activity activity, tg0 tg0Var) {
        super(activity, false);
        this.C1 = tg0Var;
    }

    @Override // org.telegram.ui.ActionBar.ActionBarLayout, yw5
    public final d01 getBottomSheet() {
        return ((d01[]) this.C1.b)[0];
    }
}
