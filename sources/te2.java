// default package

import android.content.Context;
import org.telegram.ui.Components.RadioButton;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class te2 extends RadioButton {
    public final /* synthetic */ ue2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public te2(ue2 ue2Var, Context context) {
        super(context);
        this.y = ue2Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.y.invalidate();
    }
}
