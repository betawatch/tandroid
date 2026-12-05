// default package

import android.content.Context;
import org.telegram.ui.Components.RadioButton;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class dc2 extends RadioButton {
    public final /* synthetic */ ec2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dc2(ec2 ec2Var, Context context) {
        super(context);
        this.y = ec2Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.y.invalidate();
    }
}
