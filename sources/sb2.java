// default package

import android.content.Context;
import org.telegram.ui.Components.RadioButton;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class sb2 extends RadioButton {
    public final /* synthetic */ tb2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sb2(tb2 tb2Var, Context context) {
        super(context);
        this.y = tb2Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.y.invalidate();
    }
}
