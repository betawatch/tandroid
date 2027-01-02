// default package

import android.content.Context;
import org.telegram.ui.Components.RadioButton;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ca2 extends RadioButton {
    public final /* synthetic */ da2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ca2(da2 da2Var, Context context) {
        super(context);
        this.y = da2Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.y.invalidate();
    }
}
