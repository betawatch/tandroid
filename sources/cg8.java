// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class cg8 extends a {
    public final /* synthetic */ ig8 I1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cg8(ig8 ig8Var, Activity activity) {
        super(activity, null);
        this.I1 = ig8Var;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        super.setAlpha(f);
        this.I1.b.invalidate();
    }
}
