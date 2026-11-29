// default package

import android.view.View;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class e95 extends View {
    public final /* synthetic */ db5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e95(db5 db5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.a = db5Var;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.a.J0();
        }
    }
}
