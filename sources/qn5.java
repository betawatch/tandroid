// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.ActionBarLayout;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class qn5 extends ActionBarLayout {
    public final /* synthetic */ m0 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qn5(Activity activity, m0 m0Var) {
        super(activity, false);
        this.z1 = m0Var;
    }

    @Override // org.telegram.ui.ActionBar.ActionBarLayout, wn5
    public final yx0 getBottomSheet() {
        return ((yx0[]) this.z1.b)[0];
    }
}
