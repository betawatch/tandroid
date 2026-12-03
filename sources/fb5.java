// default package

import android.view.View;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class fb5 extends View {
    public final /* synthetic */ ed5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fb5(ed5 ed5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.a = ed5Var;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.a.D0();
        }
    }
}
