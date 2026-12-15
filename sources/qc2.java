// default package

import android.content.Context;
import org.telegram.ui.Components.RadioButton;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class qc2 extends RadioButton {
    public final /* synthetic */ rc2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qc2(rc2 rc2Var, Context context) {
        super(context);
        this.y = rc2Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.y.invalidate();
    }
}
