// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.ActionBarLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class fr5 extends ActionBarLayout {
    public final /* synthetic */ ag0 C1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fr5(Activity activity, ag0 ag0Var) {
        super(activity, false);
        this.C1 = ag0Var;
    }

    @Override // org.telegram.ui.ActionBar.ActionBarLayout, lr5
    public final dz0 getBottomSheet() {
        return ((dz0[]) this.C1.b)[0];
    }
}
