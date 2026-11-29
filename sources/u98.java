// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class u98 extends a {
    public final /* synthetic */ aa8 H1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u98(aa8 aa8Var, Activity activity) {
        super(activity, null);
        this.H1 = aa8Var;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        super.setAlpha(f);
        this.H1.b.invalidate();
    }
}
