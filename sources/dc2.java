// default package

import android.content.Context;
import org.telegram.ui.Components.RadioButton;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
