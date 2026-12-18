// default package

import android.content.Context;
import org.telegram.ui.Components.RadioButton;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class td2 extends RadioButton {
    public final /* synthetic */ ud2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public td2(ud2 ud2Var, Context context) {
        super(context);
        this.y = ud2Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.y.invalidate();
    }
}
