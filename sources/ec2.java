// default package

import android.content.Context;
import org.telegram.ui.Components.RadioButton;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
