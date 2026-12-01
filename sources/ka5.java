// default package

import android.view.View;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class ka5 extends View {
    public final /* synthetic */ jc5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka5(jc5 jc5Var, LaunchActivity launchActivity) {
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
