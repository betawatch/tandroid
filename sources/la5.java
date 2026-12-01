// default package

import android.view.View;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class la5 extends View {
    public final /* synthetic */ jc5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public la5(jc5 jc5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.a = jc5Var;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.a.D0();
        }
    }
}
