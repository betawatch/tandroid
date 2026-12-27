// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class cn8 extends a {
    public final /* synthetic */ in8 L1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cn8(in8 in8Var, Activity activity) {
        super(activity, null);
        this.L1 = in8Var;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        super.setAlpha(f);
        this.L1.b.invalidate();
    }
}
