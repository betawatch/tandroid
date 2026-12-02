// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class lc8 extends a {
    public final /* synthetic */ rc8 I1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lc8(rc8 rc8Var, Activity activity) {
        super(activity, null);
        this.I1 = rc8Var;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        super.setAlpha(f);
        this.I1.b.invalidate();
    }
}
