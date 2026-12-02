// default package

import android.content.Context;
import org.telegram.ui.Components.RadioButton;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
