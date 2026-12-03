// default package

import android.view.View;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class eb5 extends View {
    public final /* synthetic */ dd5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eb5(dd5 dd5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.a = dd5Var;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.a.D0();
        }
    }
}
