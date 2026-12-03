// default package

import android.view.View;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class gb5 extends View {
    public final /* synthetic */ fd5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb5(fd5 fd5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.a = fd5Var;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.a.D0();
        }
    }
}
