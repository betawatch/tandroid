// default package

import android.content.Context;
import org.telegram.ui.Components.RadioButton;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class le2 extends RadioButton {
    public final /* synthetic */ me2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public le2(me2 me2Var, Context context) {
        super(context);
        this.y = me2Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.y.invalidate();
    }
}
