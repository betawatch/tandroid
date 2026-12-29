// default package

import android.content.Context;
import org.telegram.ui.Components.RadioButton;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class fc2 extends RadioButton {
    public final /* synthetic */ gc2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fc2(gc2 gc2Var, Context context) {
        super(context);
        this.y = gc2Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.y.invalidate();
    }
}
