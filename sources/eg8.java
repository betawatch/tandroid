// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class eg8 extends a {
    public final /* synthetic */ kg8 I1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eg8(kg8 kg8Var, Activity activity) {
        super(activity, null);
        this.I1 = kg8Var;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        super.setAlpha(f);
        this.I1.b.invalidate();
    }
}
