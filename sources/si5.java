// default package

import android.view.View;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class si5 extends View {
    public final /* synthetic */ rk5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public si5(rk5 rk5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.a = rk5Var;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.a.D0();
        }
    }
}
