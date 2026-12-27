// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class co8 extends a {
    public final /* synthetic */ io8 L1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public co8(io8 io8Var, Activity activity) {
        super(activity, null);
        this.L1 = io8Var;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        super.setAlpha(f);
        this.L1.b.invalidate();
    }
}
