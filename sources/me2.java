// default package

import android.content.Context;
import org.telegram.ui.Components.RadioButton;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class me2 extends RadioButton {
    public final /* synthetic */ ne2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public me2(ne2 ne2Var, Context context) {
        super(context);
        this.y = ne2Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.y.invalidate();
    }
}
