// default package

import android.view.View;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
