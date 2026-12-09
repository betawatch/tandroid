// default package

import android.content.Context;
import org.telegram.ui.Components.RadioButton;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class nc2 extends RadioButton {
    public final /* synthetic */ oc2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nc2(oc2 oc2Var, Context context) {
        super(context);
        this.y = oc2Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.y.invalidate();
    }
}
