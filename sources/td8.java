// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class td8 extends a {
    public final /* synthetic */ zd8 I1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public td8(zd8 zd8Var, Activity activity) {
        super(activity, null);
        this.I1 = zd8Var;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        super.setAlpha(f);
        this.I1.b.invalidate();
    }
}
