// default package

import android.content.Context;
import org.telegram.ui.Components.RadioButton;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ic2 extends RadioButton {
    public final /* synthetic */ jc2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ic2(jc2 jc2Var, Context context) {
        super(context);
        this.y = jc2Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.y.invalidate();
    }
}
