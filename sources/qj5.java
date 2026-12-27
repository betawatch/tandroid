// default package

import android.view.View;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class qj5 extends View {
    public final /* synthetic */ pl5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qj5(pl5 pl5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.a = pl5Var;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.a.E0();
        }
    }
}
