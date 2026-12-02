// default package

import android.content.Context;
import org.telegram.ui.Components.RadioButton;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class qb2 extends RadioButton {
    public final /* synthetic */ rb2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qb2(rb2 rb2Var, Context context) {
        super(context);
        this.y = rb2Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.y.invalidate();
    }
}
