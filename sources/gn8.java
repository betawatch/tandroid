// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class gn8 extends a {
    public final /* synthetic */ mn8 L1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gn8(mn8 mn8Var, Activity activity) {
        super(activity, null);
        this.L1 = mn8Var;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        super.setAlpha(f);
        this.L1.b.invalidate();
    }
}
