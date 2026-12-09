// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ff8 extends a {
    public final /* synthetic */ lf8 I1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ff8(lf8 lf8Var, Activity activity) {
        super(activity, null);
        this.I1 = lf8Var;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        super.setAlpha(f);
        this.I1.b.invalidate();
    }
}
