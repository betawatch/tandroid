// default package

import android.content.Context;
import org.telegram.ui.Components.RadioButton;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class lc2 extends RadioButton {
    public final /* synthetic */ mc2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lc2(mc2 mc2Var, Context context) {
        super(context);
        this.y = mc2Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.y.invalidate();
    }
}
