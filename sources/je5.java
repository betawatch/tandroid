// default package

import android.view.View;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class je5 extends View {
    public final /* synthetic */ jg5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public je5(jg5 jg5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.a = jg5Var;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.a.E0();
        }
    }
}
