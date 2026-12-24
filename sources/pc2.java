// default package

import android.content.Context;
import org.telegram.ui.Components.RadioButton;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class pc2 extends RadioButton {
    public final /* synthetic */ qc2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pc2(qc2 qc2Var, Context context) {
        super(context);
        this.y = qc2Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.y.invalidate();
    }
}
