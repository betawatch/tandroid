// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.ActionBarLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class cq5 extends ActionBarLayout {
    public final /* synthetic */ qcd z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cq5(Activity activity, qcd qcdVar) {
        super(activity, false);
        this.z1 = qcdVar;
    }

    @Override // org.telegram.ui.ActionBar.ActionBarLayout, iq5
    public final vy0 getBottomSheet() {
        return ((vy0[]) this.z1.a)[0];
    }
}
