// default package

import android.content.Context;
import org.telegram.ui.Components.RadioButton;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
