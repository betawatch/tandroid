// default package

import android.content.Context;
import org.telegram.ui.Components.RadioButton;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ec2 extends RadioButton {
    public final /* synthetic */ fc2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ec2(fc2 fc2Var, Context context) {
        super(context);
        this.y = fc2Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.y.invalidate();
    }
}
