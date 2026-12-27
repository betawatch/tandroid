// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.ActionBarLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qw5 extends ActionBarLayout {
    public final /* synthetic */ tg0 C1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qw5(Activity activity, tg0 tg0Var) {
        super(activity, false);
        this.C1 = tg0Var;
    }

    @Override // org.telegram.ui.ActionBar.ActionBarLayout, ww5
    public final d01 getBottomSheet() {
        return ((d01[]) this.C1.b)[0];
    }
}
