// default package

import android.content.Context;
import org.telegram.ui.Components.RadioButton;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ue2 extends RadioButton {
    public final /* synthetic */ ve2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ue2(ve2 ve2Var, Context context) {
        super(context);
        this.y = ve2Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.y.invalidate();
    }
}
