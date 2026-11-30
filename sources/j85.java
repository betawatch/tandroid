// default package

import android.view.View;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class j85 extends View {
    public final /* synthetic */ ha5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j85(ha5 ha5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.a = ha5Var;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.a.J0();
        }
    }
}
