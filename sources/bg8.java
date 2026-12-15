// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class bg8 extends a {
    public final /* synthetic */ hg8 I1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bg8(hg8 hg8Var, Activity activity) {
        super(activity, null);
        this.I1 = hg8Var;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        super.setAlpha(f);
        this.I1.b.invalidate();
    }
}
