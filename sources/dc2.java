// default package

import android.content.Context;
import org.telegram.ui.Components.RadioButton;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
