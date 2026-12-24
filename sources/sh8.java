// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class sh8 extends a {
    public final /* synthetic */ zh8 I1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sh8(zh8 zh8Var, Activity activity) {
        super(activity, null);
        this.I1 = zh8Var;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        super.setAlpha(f);
        this.I1.b.invalidate();
    }
}
