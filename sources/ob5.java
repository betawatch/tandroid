// default package

import android.view.View;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ob5 extends View {
    public final /* synthetic */ nd5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ob5(nd5 nd5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.a = nd5Var;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.a.D0();
        }
    }
}
