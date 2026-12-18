// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class um8 extends a {
    public final /* synthetic */ an8 L1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public um8(an8 an8Var, Activity activity) {
        super(activity, null);
        this.L1 = an8Var;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        super.setAlpha(f);
        this.L1.b.invalidate();
    }
}
